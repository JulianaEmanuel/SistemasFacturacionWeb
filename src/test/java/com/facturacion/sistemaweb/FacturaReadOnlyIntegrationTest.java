package com.facturacion.sistemaweb;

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
}
