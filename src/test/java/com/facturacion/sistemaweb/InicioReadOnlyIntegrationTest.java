package com.facturacion.sistemaweb;

import java.math.BigDecimal;
import java.util.List;
import com.facturacion.sistemaweb.service.InicioService.Actividad;
import com.facturacion.sistemaweb.service.InicioService.Totales;
import org.springframework.test.context.jdbc.Sql;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import com.facturacion.sistemaweb.repository.InicioRepository;

@SpringBootTest @ActiveProfiles("postgres") @Transactional(readOnly=true)
class InicioReadOnlyIntegrationTest {
    @Autowired InicioRepository inicio;
    @Autowired JdbcTemplate jdbc;
    @Test void indicadoresCoincidenConLasTablasSinEscribir() {
        assertEquals(jdbc.queryForObject("SELECT COUNT(*) FROM dbo.Persona",Long.class).longValue(),inicio.clientes());
        assertEquals(jdbc.queryForObject("SELECT COUNT(*) FROM dbo.Producto",Long.class).longValue(),inicio.productos());
        assertEquals(jdbc.queryForObject("SELECT COUNT(*) FROM dbo.Factura",Long.class).longValue(),inicio.totales(null).facturas());
        var total=jdbc.queryForObject("SELECT COALESCE(SUM(TOTAL_FACTURA),0) FROM dbo.Factura",java.math.BigDecimal.class);
        assertEquals(0,total.compareTo(inicio.totales(null).ventas()));assertTrue(inicio.recientes(null).size()<=5);
    }
    @Test void alcanceAjenoInexistenteNoDevuelveDatos() {
        assertEquals(0,inicio.totales(-1L).facturas());assertEquals(0,inicio.totales(-1L).ventas().signum());assertTrue(inicio.recientes(-1L).isEmpty());
    }

    @Test
    @Transactional
    @Sql({"/integration/h14-empleados.sql", "/integration/h14-facturas.sql"})
    void indicadoresYActividadRecienteRespetanElAlcanceDelEmpleado() {
        assertEquals(6, inicio.clientes());
        assertEquals(4, inicio.productos());
        assertEquals(new Totales(2, new BigDecimal("43.0000")), inicio.totales(null));
        assertEquals(new Totales(1, new BigDecimal("28.0000")), inicio.totales(14001L));
        assertEquals(new Totales(1, new BigDecimal("15.0000")), inicio.totales(14002L));
        var recientes = inicio.recientes(null);
        assertEquals(List.of(14002L, 14001L), recientes.stream().map(Actividad::id).toList());
        assertEquals(List.of(new BigDecimal("15.0000"), new BigDecimal("28.0000")),
            recientes.stream().map(Actividad::total).toList());
        assertEquals(List.of("Cliente Integración", "Cliente Integración"),
            recientes.stream().map(Actividad::cliente).toList());
        assertEquals(List.of(14001L), inicio.recientes(14001L).stream().map(Actividad::id).toList());
    }
}
