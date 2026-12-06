package com.facturacion.sistemaweb;

import java.util.List;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.*;
import com.facturacion.sistemaweb.model.*;
import com.facturacion.sistemaweb.repository.ReporteRepository;

/** Solo SELECT reales: no crea facturas, usuarios ni datos de preparación. */
@SpringBootTest @ActiveProfiles("postgres") @Transactional(readOnly=true,isolation=Isolation.SERIALIZABLE)
class ReporteReadOnlyIntegrationTest {
    @Autowired ReporteRepository repository;
    @Autowired JdbcTemplate jdbc;
    ReporteFiltro.Validado filtro(String agrupacion,String orden,Long empleado) {
        return new ReporteFiltro.Validado(LocalDate.of(2026,1,1),LocalDate.of(2026,12,31),null,null,empleado,agrupacion,orden,"",10);
    }
    @Test void agrupacionesYRankingsEjecutanContraPostgreSql() {
        for(var tipo:ReporteTipo.values()) { repository.resumen(tipo,filtro("dia","cantidad",null));repository.filas(tipo,filtro("dia","cantidad",null)); }
        repository.filas(ReporteTipo.VENTAS,filtro("mes","cantidad",null));repository.filas(ReporteTipo.VENTAS,filtro("factura","cantidad",null));
        repository.filas(ReporteTipo.PRODUCTOS,filtro("dia","importe",null));
    }
    @Test void alcanceSinEmpleadoValidoNoDevuelveDatos() {
        for(var tipo:ReporteTipo.values()) {
            var f=filtro("dia","cantidad",-1L);assertEquals(0,repository.resumen(tipo,f).facturas());assertTrue(repository.filas(tipo,f).isEmpty());
        }
    }
    @Test void cabecerasNoSeMultiplicanPorDetalle() {
        var f=filtro("dia","cantidad",null);var r=repository.resumen(ReporteTipo.RESUMEN,f);
        var esperado=jdbc.queryForObject("SELECT COALESCE(SUM(TOTAL_FACTURA),0) FROM dbo.Factura WHERE FECHA_FACTURA>=? AND FECHA_FACTURA<?",BigDecimal.class,f.inicio(),f.finExclusivo());
        assertEquals(0,esperado.compareTo(r.total()));
        var count=jdbc.queryForObject("SELECT COUNT(*) FROM dbo.Factura WHERE FECHA_FACTURA>=? AND FECHA_FACTURA<?",Long.class,f.inicio(),f.finExclusivo());assertEquals(count,r.facturas());
    }
    @Test void filtroProductoSoloIncluyeSusLineasHistoricas() {
        var f=new ReporteFiltro.Validado(LocalDate.of(2026,1,1),LocalDate.of(2026,12,31),null,-1L,null,"dia","cantidad","",10);
        assertEquals(0,repository.resumen(ReporteTipo.PRODUCTOS,f).facturas());assertTrue(repository.filas(ReporteTipo.PRODUCTOS,f).isEmpty());
    }

    @Test
    @Transactional(isolation = Isolation.SERIALIZABLE)
    @Sql({"/integration/h14-empleados.sql", "/integration/h14-facturas.sql"})
    void ventasAgrupanCabecerasSinMultiplicarlasPorDetallesOPagos() {
        assertEquals(new ReporteResultado.Resumen(2, new BigDecimal("40"), new BigDecimal("3"), new BigDecimal("43")),
            repository.resumen(ReporteTipo.RESUMEN, filtro("dia", "cantidad", null)));
        var dias = repository.filas(ReporteTipo.VENTAS, filtro("dia", "cantidad", null));
        assertEquals(List.of("2026-06-10", "2026-06-11"), dias.stream().map(ReporteResultado.Fila::id).toList());
        assertEquals(List.of(1L, 1L), dias.stream().map(ReporteResultado.Fila::facturas).toList());
        assertEquals(List.of(new BigDecimal("28.0000"), new BigDecimal("15.0000")),
            dias.stream().map(ReporteResultado.Fila::total).toList());
        var mes = repository.filas(ReporteTipo.VENTAS, filtro("mes", "cantidad", null));
        assertEquals(1, mes.size());
        assertEquals("2026-06", mes.getFirst().id());
        assertEquals(2, mes.getFirst().facturas());
        assertEquals(new BigDecimal("43.0000"), mes.getFirst().total());
        var facturas = repository.filas(ReporteTipo.VENTAS, filtro("factura", "cantidad", null));
        assertEquals(List.of("14001", "14002"), facturas.stream().map(ReporteResultado.Fila::id).toList());
        assertEquals(List.of(new BigDecimal("28.0000"), new BigDecimal("15.0000")),
            facturas.stream().map(ReporteResultado.Fila::total).toList());
        assertEquals(2L, jdbc.queryForObject(
            "SELECT count(*) FROM dbo.FacturaPago WHERE id_factura IN (14001, 14002)", Long.class));
        assertEquals(new BigDecimal("43.0000"), jdbc.queryForObject(
            "SELECT sum(importe) FROM dbo.FacturaPago WHERE id_factura IN (14001, 14002)", BigDecimal.class));
        assertEquals(new ReporteResultado.Resumen(1, new BigDecimal("25"), new BigDecimal("3"), new BigDecimal("28")),
            repository.resumen(ReporteTipo.VENTAS, filtro("dia", "cantidad", 14001L)));
    }

    @Test
    @Transactional(isolation = Isolation.SERIALIZABLE)
    @Sql({"/integration/h14-empleados.sql", "/integration/h14-facturas.sql"})
    void productosAgrupanCantidadesEImportesPorLineaHistorica() {
        var ranking = repository.filas(ReporteTipo.PRODUCTOS, filtro("dia", "cantidad", null));
        assertEquals(List.of("14002", "14001"), ranking.stream().map(ReporteResultado.Fila::id).toList());
        assertEquals(List.of(2L, 1L), ranking.stream().map(ReporteResultado.Fila::facturas).toList());
        assertEquals(List.of(new BigDecimal("4.00"), new BigDecimal("2.00")),
            ranking.stream().map(ReporteResultado.Fila::cantidad).toList());
        assertEquals(List.of(new BigDecimal("20.0000"), new BigDecimal("23.0000")),
            ranking.stream().map(ReporteResultado.Fila::total).toList());

        var f = new ReporteFiltro.Validado(LocalDate.of(2026, 1, 1), LocalDate.of(2026, 12, 31),
            null, 14002L, null, "dia", "cantidad", "", 10);
        assertEquals(new ReporteResultado.Resumen(2, new BigDecimal("20"), BigDecimal.ZERO, new BigDecimal("20")),
            repository.resumen(ReporteTipo.PRODUCTOS, f));
        assertEquals(List.of(ranking.getFirst()), repository.filas(ReporteTipo.PRODUCTOS, f));
    }
}
