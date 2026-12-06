package com.facturacion.sistemaweb;

import static org.hamcrest.Matchers.hasProperty;
import static org.hamcrest.Matchers.is;
import org.springframework.test.context.jdbc.Sql;

import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import com.facturacion.sistemaweb.repository.EmpleadoRepository;

/** Solo GET y SELECT contra PostgreSQL. Ninguna operación de escritura real. */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("postgres")
@Transactional(readOnly = true)
@org.springframework.security.test.context.support.WithMockUser(authorities={"USER","ACCOUNT_ID_1"})
class EmpleadoReadOnlyIntegrationTest {
    @org.springframework.test.context.bean.override.mockito.MockitoBean
    com.facturacion.sistemaweb.repository.AdministracionRepository sesiones;
    @org.springframework.test.context.bean.override.mockito.MockitoBean
    com.facturacion.sistemaweb.security.CredencialVersionRepository versiones;
    @org.junit.jupiter.api.BeforeEach void sesionAutenticada() {
        org.mockito.Mockito.when(versiones.sesionVigente(org.mockito.ArgumentMatchers.eq(1L),org.mockito.ArgumentMatchers.anyCollection()))
            .thenReturn(true);
        org.mockito.Mockito.when(sesiones.buscarNombre(org.mockito.ArgumentMatchers.anyString()))
            .thenReturn(java.util.Optional.of(new com.facturacion.sistemaweb.model.UsuarioResumen(1L, 1, "user", "OPERADOR", true)));
    }
    @org.junit.jupiter.api.BeforeEach void sesionAdministrativa() {
        org.mockito.Mockito.when(sesiones.esAdmin("user","ADMINISTRADOR")).thenReturn(true);
    }
    @Autowired MockMvc mvc;
    @Autowired EmpleadoRepository repository;
    @Test void rutasYConsultasRealesDeLectura() throws Exception {
        mvc.perform(get("/modulos/empleados")).andExpect(status().isOk()).andExpect(view().name("empleados/lista"));
        mvc.perform(get("/modulos/empleados").param("q", "consulta-sin-escrituras"))
            .andExpect(status().isOk()).andExpect(view().name("empleados/lista"));
        mvc.perform(get("/modulos/empleados/nuevo")).andExpect(status().isOk()).andExpect(view().name("empleados/formulario"));
        repository.personasDisponibles(-1L); repository.usuariosDisponibles(-1L);
        assertFalse(repository.personaAsignada(-1L, null));
        assertFalse(repository.usuarioAsignado(-1L, null));
        assertFalse(repository.tieneFacturas(-1L));
        var empleados = repository.buscar("");
        if (!empleados.isEmpty()) {
            Long id = empleados.getFirst().getIdEmpleado();
            mvc.perform(get("/modulos/empleados/" + id + "/editar"))
                .andExpect(status().isOk()).andExpect(view().name("empleados/formulario"));
        }
        mvc.perform(get("/modulos/empleados/0/editar")).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    @Sql("/integration/h14-empleados.sql")
    void editarEmpleadoExistenteCargaSusAsociaciones() throws Exception {
        mvc.perform(get("/modulos/empleados/14001/editar"))
            .andExpect(status().isOk())
            .andExpect(view().name("empleados/formulario"))
            .andExpect(model().attribute("modoEdicion", true))
            .andExpect(model().attribute("formAction", "/modulos/empleados/14001/editar"))
            .andExpect(model().attribute("empleadoForm", hasProperty("idPersona", is(14001L))))
            .andExpect(model().attribute("empleadoForm", hasProperty("idUsuario", is(14001L))));
    }
}
