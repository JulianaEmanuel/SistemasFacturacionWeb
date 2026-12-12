# Registro de solicitudes de cambio

## 1. Información general

- **Proyecto:** SistemasFacturacionWeb.
- **Integrantes:** Bedon y Juliana Enmanuel.
- **Fecha:** 12/12/2026.
- **Objetivo:** Gestionar dos solicitudes de cambio compatibles, provocar un conflicto controlado y resolverlo preservando ambos aportes.

## 2. SCR-03 — Motivo de anulación de facturas

- **Solicitante y responsable:** Bedon.
- **Tipo:** Mejora.
- **Prioridad:** Media.
- **Estado:** Aprobada, pendiente de implementación.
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

### Resultado de verificación

Pendiente de implementación y comprobación.

## 3. SCR-04 — Permisos de anulación de facturas

- **Solicitante y responsable:** Juliana Enmanuel.
- **Tipo:** Mejora.
- **Prioridad:** Media.
- **Estado:** Aprobada, pendiente de implementación.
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

### Resultado de verificación

Pendiente de implementación y comprobación.

## 4. Análisis de compatibilidad

Las solicitudes SCR-03 y SCR-04 son compatibles porque sus requisitos informativos pueden coexistir en el mismo aviso.

El conflicto se producirá de manera controlada al modificar la misma línea desde dos ramas independientes creadas a partir de un mismo commit.

La resolución deberá conservar los aportes de ambos integrantes sin eliminar el aviso original.

El alcance es exclusivamente informativo. No se implementará la anulación efectiva de facturas ni se modificarán los controles de autorización existentes.

## 5. Trazabilidad de la integración

| Elemento | Registro |
|---|---|
| Issue SCR-03 | #11 |
| Issue SCR-04 | #12 |
| Aprobación SCR-03 | Juliana Enmanuel — 12/12/2026 |
| Aprobación SCR-04 | Bedon — 12/12/2026 |
| Commit de partida común | Pendiente |
| Rama SCR-03 | Pendiente |
| Commit SCR-03 | Pendiente |
| PR SCR-03 | Pendiente |
| Rama SCR-04 | Pendiente |
| Commit SCR-04 | Pendiente |
| PR SCR-04 | Pendiente |
| Primer merge | Pendiente |
| Commit de resolución | Pendiente |
| Merge final | Pendiente |

## 6. Resolución del conflicto

Pendiente de ejecución y justificación.

## 7. Verificación final

| Criterio | Resultado |
|---|---|
| Conservación del aviso original | Pendiente |
| Información sobre el motivo de anulación | Pendiente |
| Información sobre los permisos | Pendiente |
| Ausencia de marcadores de conflicto | Pendiente |
| Conservación del funcionamiento existente | Pendiente |