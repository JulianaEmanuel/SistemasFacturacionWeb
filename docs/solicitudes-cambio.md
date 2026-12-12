# Registro de solicitudes de cambio

## 1. Información general

- **Proyecto:** SistemasFacturacionWeb.
- **Integrantes:** Bedon y Juliana Enmanuel.
- **Fecha:** 12/12/2026.
- **Repositorio:** https://github.com/JulianaEmanuel/SistemasFacturacionWeb
- **Objetivo:** Gestionar dos solicitudes de cambio compatibles, provocar un conflicto controlado y resolverlo preservando ambos aportes.
- **Estado final:** Solicitudes implementadas, integradas y verificadas mediante pruebas aisladas.

## 2. SCR-03 — Motivo de anulación de facturas

- **Solicitante y responsable:** Bedon.
- **Tipo:** Mejora.
- **Prioridad:** Media.
- **Estado:** Implementada, integrada y verificada.
- **Issue:** [#11](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/issues/11).

### Descripción

Ampliar el aviso de indisponibilidad de anulación de facturas para informar que su futura implementación requerirá un motivo de anulación.

### Justificación

Informar al usuario sobre la necesidad de justificar las futuras anulaciones, favoreciendo la trazabilidad de las operaciones.

### Elemento de configuración afectado

`src/main/resources/templates/facturas/detalle.html`, línea 24.

### Evaluación de impacto

- Impacto bajo, limitado a la interfaz.
- No requiere cambios en la base de datos.
- No modifica la lógica de facturación ni la integración con el SRI.
- Existe riesgo de conflicto con SCR-04 porque ambas modifican la misma línea.

### Criterios de aceptación

1. El aviso mantiene la indicación de que la anulación todavía no está disponible.
2. El aviso informa que la futura anulación requerirá un motivo.
3. No se modifica el funcionamiento existente de la pantalla.

### Decisión

- **Evaluadora:** Juliana Enmanuel.
- **Nivel de autoridad:** 1.
- **Decisión:** ACEPTAR.
- **Justificación:** El cambio tiene impacto bajo y se limita al aviso del detalle de facturas. Es una mejora informativa dentro del alcance del módulo que aclara que las futuras anulaciones deberán justificarse con un motivo.
- **Fecha de aprobación:** 12/12/2026.
- **Evidencia:** [Comentario de aprobación del SCCB](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/issues/11#issuecomment-7656782314).

### Implementación

- **Rama:** `feature/11-motivo-anulacion`.
- **Commit:** `1f3633f47bb8e279cdd88df110cb0b4612bc6f2f`.
- **Pull Request:** [#14](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/pull/14).

Aviso incorporado:

> La anulación de facturas aún no está disponible. Cuando se implemente, se requerirá un motivo de anulación.

### Resultado de verificación

**Cumple.** Se comprobó la conservación del aviso original y la incorporación del requisito del motivo. Las 27 pruebas aisladas de FacturaControllerTest fueron aprobadas y se verificó el HTML generado mediante Thymeleaf y MockMvc.

El requisito se conserva en la resolución definitiva integrada en `main`.

## 3. SCR-04 — Permisos de anulación de facturas

- **Solicitante y responsable:** Juliana Enmanuel.
- **Tipo:** Mejora.
- **Prioridad:** Media.
- **Estado:** Implementada, integrada y verificada.
- **Issue:** [#12](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/issues/12).

### Descripción

Ampliar el aviso de indisponibilidad de anulación de facturas para informar que su futura implementación requerirá permisos específicos.

### Justificación

Informar que la futura anulación será una operación restringida a usuarios autorizados.

### Elemento de configuración afectado

`src/main/resources/templates/facturas/detalle.html`, línea 24.

### Evaluación de impacto

- Impacto bajo, limitado a la interfaz.
- No requiere cambios en la base de datos.
- No modifica los permisos actuales ni la integración con el SRI.
- Existe riesgo de conflicto con SCR-03 porque ambas modifican la misma línea.

### Criterios de aceptación

1. El aviso mantiene la indicación de que la anulación todavía no está disponible.
2. El aviso informa que la futura anulación requerirá permisos específicos.
3. No se modifica el funcionamiento existente de la pantalla.

### Decisión

- **Evaluador:** Bedon.
- **Nivel de autoridad:** 1.
- **Decisión:** ACEPTAR.
- **Justificación:** La solicitud mejora la información presentada al usuario sobre los permisos requeridos para futuras anulaciones, sin modificar los permisos actuales, la base de datos ni la lógica de facturación. Es compatible con SCR-03.
- **Fecha de aprobación:** 12/12/2026.
- **Evidencia:** [Comentario de aprobación del SCCB](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/issues/12#issuecomment-7656767397).

### Procedimiento de comprobación

1. Abrir el detalle de una factura de prueba.
2. Verificar que el aviso indique que la anulación aún no está disponible y que, cuando se habilite, requerirá permisos específicos.

### Implementación

- **Rama:** `feature/12-permisos-anulacion`.
- **Commit:** `a0351df113dc53249166356e937da5d76f713450`.
- **Pull Request:** [#15](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/pull/15).

Aviso incorporado:

> La anulación de facturas aún no está disponible. Cuando se habilite, requerirá permisos específicos.

### Resultado de verificación

**Cumple.** La revisión del cambio y la verificación final del HTML generado confirmaron que el requisito de permisos específicos se conserva junto con el requisito del motivo de anulación.

La suite aislada ejecutada después de la integración aprobó 27 de 27 pruebas.

## 4. Análisis de compatibilidad

Las solicitudes SCR-03 y SCR-04 son compatibles porque sus requisitos informativos pueden coexistir en el mismo aviso.

El conflicto se produjo de manera controlada al modificar la misma línea desde dos ramas independientes creadas a partir de un mismo commit.

La resolución conserva los aportes de ambos integrantes sin eliminar el aviso original.

El alcance es exclusivamente informativo. No se implementó la anulación efectiva de facturas ni se modificaron los controles de autorización existentes.

## 5. Trazabilidad de la integración

| Elemento | Registro |
|---|---|
| Issue SCR-03 | #11 |
| Issue SCR-04 | #12 |
| Aprobación SCR-03 | Juliana Enmanuel — 12/12/2026 |
| Aprobación SCR-04 | Bedon — 12/12/2026 |
| PR de aprobación documental | #13 |
| Commit de partida común | `6edb04716fd840187b5c99a77bf1e2b80008fffa` |
| Rama SCR-03 | `feature/11-motivo-anulacion` |
| Commit SCR-03 | `1f3633f47bb8e279cdd88df110cb0b4612bc6f2f` |
| PR SCR-03 | #14 |
| Rama SCR-04 | `feature/12-permisos-anulacion` |
| Commit SCR-04 | `a0351df113dc53249166356e937da5d76f713450` |
| PR SCR-04 | #15 |
| Primer merge | `ce1608d25b4a5df88381ba614345510b3f39b9bb` |
| Merge de resolución | `2a9651793432fa09b14b213b8e27bc0b77f833fc` |
| Ajuste definitivo del aviso | `1bbe597191b52cc0ba97ef94edf53fc5eb439cd6` |
| Merge final | `673655ce1a9020bfa714fb0cdee1c6912e9a65c8` |

### Enlaces de evidencia

- [PR #13 — Registro y aprobación de solicitudes](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/pull/13).
- [PR #14 — Implementación de SCR-03](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/pull/14).
- [PR #15 — Implementación de SCR-04 y resolución del conflicto](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/pull/15).
- [Commit de partida común](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/commit/6edb04716fd840187b5c99a77bf1e2b80008fffa).
- [Commit de resolución](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/commit/2a9651793432fa09b14b213b8e27bc0b77f833fc).
- [Commit de ajuste definitivo](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/commit/1bbe597191b52cc0ba97ef94edf53fc5eb439cd6).
- [Commit de integración final](https://github.com/JulianaEmanuel/SistemasFacturacionWeb/commit/673655ce1a9020bfa714fb0cdee1c6912e9a65c8).

## 6. Resolución del conflicto

### 6.1. Origen del conflicto

Ambas ramas se crearon a partir del commit `6edb047` y modificaron independientemente la línea 24 del archivo `detalle.html`.

Después de integrar el PR #14 en `main`, GitHub detectó un conflicto de contenido en el PR #15 e impidió su integración automática.

### 6.2. Reproducción local

Juliana ejecutó los siguientes comandos desde su rama:

```powershell
git switch feature/12-permisos-anulacion
git fetch origin
git merge origin/main
```

Git informó de un conflicto de contenido en `src/main/resources/templates/facturas/detalle.html`.

Se obtuvieron capturas del conflicto detectado por GitHub y de los marcadores de conflicto visibles en Visual Studio Code antes de resolverlos.

### 6.3. Evaluación de alternativas

| Alternativa | Consecuencia |
|---|---|
| Conservar únicamente el cambio de Juliana | Se pierde el requisito del motivo de anulación de SCR-03. |
| Conservar únicamente el cambio de Bedon | Se pierde el requisito de permisos específicos de SCR-04. |
| Conservar ambos avisos por separado | Se duplica innecesariamente el aviso de indisponibilidad. |
| Combinar ambos requisitos en un único aviso | Se preservan los aportes y se evita la duplicación. |

### 6.4. Decisión y justificación

Se adoptó una resolución que combina ambos requisitos en un único aviso informativo.

La decisión se justifica porque las solicitudes son compatibles y complementarias. Ninguna contradice a la otra y ambas pueden comunicarse mediante un solo elemento de interfaz, conservando el diseño y el atributo de accesibilidad existentes.

### 6.5. Resultado definitivo

```html
<div class="alert alert-info" role="status">La anulación de facturas aún no está disponible. Cuando se habilite, requerirá un motivo de anulación y permisos específicos.</div>
```

La resolución fue realizada por Juliana y publicada mediante los commits `2a96517` y `1bbe597`.

Bedon revisó y aprobó formalmente el PR #15. Posteriormente, se realizó el merge definitivo en `main`, registrado mediante el commit `673655c`.

## 7. Verificación final

### 7.1. Resultados de los criterios de aceptación

| Criterio | Resultado | Evidencia |
|---|---|---|
| Conservación del aviso original | Cumple | Plantilla y HTML renderizado. |
| Información sobre el motivo de anulación | Cumple | Aviso definitivo en la línea 24. |
| Información sobre los permisos específicos | Cumple | Aviso definitivo en la línea 24. |
| Existencia de un único aviso combinado | Cumple | Una aparición en el HTML renderizado. |
| Ausencia de marcadores de conflicto | Cumple | Cero marcadores en la plantilla y cero entradas sin resolver en el índice. |
| Conservación de estilos y accesibilidad | Cumple | Clases `alert alert-info` y atributo `role="status"`. |
| Conservación del funcionamiento cubierto por las pruebas | Cumple | 27 de 27 pruebas aprobadas. |
| Integridad de los archivos versionados | Cumple | Directorio de trabajo limpio después de la verificación. |
| Comprobación visual en navegador | Pendiente | Se verificó el HTML generado, no la aplicación en ejecución. |

### 7.2. Comprobación de ausencia de marcadores

```powershell
git grep -n -E '^(<<<<<<<|=======|>>>>>>>)' -- src/main/resources/templates/facturas/detalle.html
```

**Resultado:** no se encontraron marcadores de conflicto en el archivo afectado.

### 7.3. Comprobación de ambos requisitos

```powershell
git grep -n "motivo de anulación y permisos específicos" -- src/main/resources/templates/facturas/detalle.html
```

**Resultado:** se encontró el aviso combinado en la línea 24, conservando ambos requisitos.

### 7.4. Pruebas automatizadas

La verificación final se realizó sobre la rama `main`, en el commit `673655ce1a9020bfa714fb0cdee1c6912e9a65c8`.

| Indicador | Resultado |
|---|---|
| Suite ejecutada | FacturaControllerTest |
| Entorno | Maven offline y servicios simulados |
| Pruebas ejecutadas | 27 |
| Pruebas aprobadas | 27 |
| Fallos | 0 |
| Errores | 0 |
| Pruebas omitidas | 0 |
| Código de salida de Maven | 0 |
| Renderizado Thymeleaf mediante MockMvc | Correcto |
| Apariciones del aviso combinado | 1 |
| Archivos versionados modificados durante las pruebas | 0 |

Evidencias locales generadas:

- `target/surefire-reports/com.facturacion.sistemaweb.FacturaControllerTest.txt`.
- `target/ui-completo/facturas-detalle.html`.

### 7.5. Limitaciones y observaciones

- Las pruebas se realizaron de manera aislada con servicios simulados.
- No se realizaron conexiones a Supabase, SRI ni SMTP externo.
- No se inició PostgreSQL local ni la aplicación como servicio.
- No se realizó una comprobación visual en navegador.
- Los resultados funcionales se limitan a los comportamientos cubiertos por FacturaControllerTest.
- Los cambios informan sobre requisitos futuros, pero no implementan la anulación efectiva ni controles de permisos.
- El PR #14 se integró antes de abrir el PR #15 y sin una aprobación formal registrada en el Pull Request. Sin embargo, SCR-03 había sido aprobada previamente por el SCCB.
- La aprobación formal del PR #15 por Bedon quedó registrada en GitHub.

## 8. Aportes por integrante

| Integrante | Aportes |
|---|---|
| Bedon | Registro de SCR-03, evaluación y aprobación de SCR-04, documentación de solicitudes, implementación del requisito del motivo, pruebas individuales, publicación del PR #14, primer merge, revisión y aprobación del PR #15, merge final y verificación técnica de la integración. |
| Juliana Enmanuel | Registro de SCR-04, evaluación y aprobación de SCR-03, procedimiento documental de comprobación, implementación del requisito de permisos, publicación del PR #15, reproducción local del conflicto, resolución manual y ajuste definitivo del aviso combinado. |

## 9. Conclusión

La práctica permitió gestionar dos solicitudes de cambio compatibles mediante un proceso de registro, evaluación, aprobación, implementación independiente e integración controlada.

Las ramas partieron del mismo commit y modificaron la misma línea, lo que produjo un conflicto de contenido reproducible. La resolución preservó los aportes de ambos integrantes y mantuvo un único aviso informativo.

La verificación estática y las 27 pruebas automatizadas aprobadas respaldan el cumplimiento de los criterios informativos y de los comportamientos cubiertos por la suite ejecutada.

El historial de Git, los issues, los Pull Requests y los hashes registrados permiten establecer la trazabilidad de las decisiones, las modificaciones y la integración final.