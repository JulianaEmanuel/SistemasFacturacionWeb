package com.facturacion.sistemaweb.config;

import java.util.Objects;
import org.springframework.beans.factory.SmartInitializingSingleton;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.jdbc.core.JdbcTemplate;

@Configuration(proxyBeanMethods = false)
@Profile("pruebas")
class AmbientePruebasConfiguration {
    @Bean
    SmartInitializingSingleton verificarBasePruebas(
            JdbcTemplate jdbc,
            @Value("${DB_PRUEBAS_NAME:sistemafacturacionweb_pruebas}") String baseEsperada,
            @Value("${DB_PRUEBAS_HOST:localhost}") String hostPruebas,
            @Value("${DB_PRUEBAS_PORT:5432}") String portPruebas,
            @Value("${DB_PRUEBAS_USER:facturacion_pruebas}") String userPruebas,
            @Value("${DB_HOST:localhost}") String hostPrincipal,
            @Value("${DB_PORT:5432}") String portPrincipal,
            @Value("${DB_NAME:sistemafacturacionweb}") String basePrincipal,
            @Value("${DB_USER:postgres}") String userPrincipal) {
        return () -> {
            String base = jdbc.queryForObject("select current_database()", String.class);
            if (!Objects.equals(baseEsperada, base)) {
                throw new IllegalStateException("El perfil pruebas requiere la base " + baseEsperada + ".");
            }
            boolean mismoDestino = Objects.equals(hostPruebas, hostPrincipal)
                    && Objects.equals(portPruebas, portPrincipal)
                    && Objects.equals(base, basePrincipal)
                    && Objects.equals(userPruebas, userPrincipal);
            if (mismoDestino) {
                throw new IllegalStateException("El perfil pruebas no puede apuntar a la misma base que el ambiente principal.");
            }
        };
    }
}
