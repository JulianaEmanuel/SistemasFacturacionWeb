package com.facturacion.sistemaweb;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;
import java.util.List;
import com.facturacion.sistemaweb.model.Factura;
import org.springframework.test.context.jdbc.Sql;

import org.junit.jupiter.api.Test;
import org.postgresql.Driver;
import org.postgresql.PGProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.PageRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.jdbc.core.JdbcTemplate;
import com.facturacion.sistemaweb.repository.*;

/** Únicamente SELECT reales: no emite facturas ni actualiza registros. */
@SpringBootTest @ActiveProfiles("postgres") @Transactional(readOnly=true)
class FacturaReadOnlyIntegrationTest {
    @Autowired FacturaRepository facturas;
    @Autowired DetalleFacturaRepository detalles;
    @Autowired FacturaClienteRepository clientesFactura;
    @Autowired FacturaPagoRepository pagos;
    @Autowired FormaPagoRepository formasPago;
    @Autowired jakarta.persistence.EntityManager em;
    @Autowired JdbcTemplate jdbc;
    @Value("${spring.datasource.url}") String datasourceUrl;
    @Autowired com.facturacion.sistemaweb.service.EmpleadoSesionService sesion;
    @Test @Transactional(readOnly=false)
    void consultasDeBloqueoNoInsertanRegistros() {
        org.junit.jupiter.api.Assertions.assertNull(em.find(com.facturacion.sistemaweb.model.Persona.class,-1L,jakarta.persistence.LockModeType.PESSIMISTIC_READ));
        org.junit.jupiter.api.Assertions.assertNull(em.find(com.facturacion.sistemaweb.model.Producto.class,-1L,jakarta.persistence.LockModeType.PESSIMISTIC_READ));
        org.junit.jupiter.api.Assertions.assertNull(em.find(com.facturacion.sistemaweb.model.Usuario.class,-1L,jakarta.persistence.LockModeType.PESSIMISTIC_READ));
        org.junit.jupiter.api.Assertions.assertThrows(com.facturacion.sistemaweb.service.FacturaException.class,()->sesion.empleado(-1L,true));
    }
    @Test void consultasPaginadasMapeosYDetalleCompilanContraPostgreSql() {
        facturas.buscar(null,"",null,null,PageRequest.of(0,20));
        facturas.buscar(-1L,"consulta-de-lectura",java.time.LocalDateTime.of(2026,1,1,0,0),java.time.LocalDateTime.of(2027,1,1,0,0),PageRequest.of(0,20));
        facturas.completo(-1L);detalles.deFactura(-1L);
    }
    @Test void tablasDeFacturaUsanLosNombresFisicosDelEsquemaExistente() {
        var destino = Driver.parseURL(datasourceUrl, null);
        org.junit.jupiter.api.Assertions.assertNotNull(destino, "La URL JDBC configurada debe ser de PostgreSQL");
        String baseConfigurada = PGProperty.PG_DBNAME.get(destino);
        org.junit.jupiter.api.Assertions.assertNotNull(baseConfigurada, "La URL JDBC debe indicar la base de integración");
        org.junit.jupiter.api.Assertions.assertEquals(baseConfigurada,
            jdbc.queryForObject("SELECT current_database()",String.class));
        clientesFactura.findById(-1L);
        pagos.findByIdFactura(-1L);
        formasPago.findByActivaTrueOrderByNombreAsc();
    }

    @Test
    @Transactional
    @Sql({"/integration/h14-empleados.sql", "/integration/h14-facturas.sql"})
    void recuperaCabecerasDetallesClienteYPagosSinDuplicados() {
        var pagina = facturas.buscar(null, "0000014003", null, null, PageRequest.of(0, 1));
        assertEquals(2, pagina.getTotalElements());
        assertEquals(14002L, pagina.getContent().getFirst().getIdFactura());
        assertEquals(List.of(14002L, 14001L),
            facturas.deCliente(14003L).stream().map(Factura::getIdFactura).toList());
        var cabecera = facturas.completo(14001L).orElseThrow();
        assertEquals(14003L, cabecera.getIdPersona());
        assertEquals(14001L, cabecera.getEmpleado().getIdEmpleado());
        assertEquals(new BigDecimal("25.0000"), cabecera.getSubtotal());
        assertEquals(new BigDecimal("28.0000"), cabecera.getTotal());

        var lineas = detalles.deFactura(14001L);
        assertEquals(2, lineas.size());
        assertEquals(List.of(14001L, 14001L), lineas.stream().map(l -> l.getFactura().getIdFactura()).toList());
        assertEquals(List.of(14001L, 14002L), lineas.stream().map(l -> l.getProducto().getIdProducto()).toList());
        assertEquals(List.of(new BigDecimal("2.00"), new BigDecimal("1.00")),
            lineas.stream().map(l -> l.getCantidad()).toList());
        assertEquals(List.of(new BigDecimal("23.0000"), new BigDecimal("5.0000")),
            lineas.stream().map(l -> l.getTotal()).toList());
        assertEquals("0000014003", clientesFactura.findById(14001L).orElseThrow().getIdentificacion());
        assertEquals("0000014003", clientesFactura.findById(14002L).orElseThrow().getIdentificacion());
        var efectivo = pagos.findByIdFactura(14001L).orElseThrow();
        var transferencia = pagos.findByIdFactura(14002L).orElseThrow();
        var formasActivas = formasPago.findByActivaTrueOrderByNombreAsc();
        assertEquals("EFECTIVO", formasActivas.stream().filter(forma -> forma.getId().equals(efectivo.getIdFormaPago()))
            .findFirst().orElseThrow().getCodigo());
        assertEquals(new BigDecimal("28.0000"), efectivo.getImporte());
        assertEquals("TRANSFERENCIA", formasActivas.stream().filter(forma -> forma.getId().equals(transferencia.getIdFormaPago()))
            .findFirst().orElseThrow().getCodigo());
        assertEquals(new BigDecimal("15.0000"), transferencia.getImporte());
    }
}
