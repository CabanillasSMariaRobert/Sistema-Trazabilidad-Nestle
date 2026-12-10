# Checklist para el Proyecto Final

Contraste entre la consigna de la Semana 18, el Avance 3 y el estado actual del proyecto.

## 1. Diagnóstico rápido

| Elemento | Estado | Acción |
|---|---|---|
| Introducción, justificación, objetivos y aspectos de la organización | Completo | Revisar redacción y APA. |
| Ámbito del proyecto: área, RRHH, software, hardware y cronograma | Completo | Verificar coherencia con el cronograma real. |
| Fase de inicio: modelado del negocio, análisis del negocio y requerimientos | Completo | Mantener. |
| Casos de uso CU-01 a CU-12 y especificaciones | Completo | Agregar el diagrama de casos de uso si solo están las tablas. |
| Análisis del sistema: paquetes, entidades, realizaciones, comunicación y secuencia | Completo | Verificar que las realizaciones y diagramas estén insertados como figuras. |
| Modelo conceptual, lógico y físico | Parcial | Insertar el **diagrama conceptual de clases**; el lógico y físico aparecen en anexos. |
| Tarjetas CRC | Completo | Mantener. |
| 3.8 Diseño del sistema | Completo | Ya está en el Avance 3 con figuras. |
| **3.9 Aplicativo** | **Falta** | Desarrollar 3.9.1, 3.9.2 y 3.9.3. |
| Conclusiones y recomendaciones | Parcial | Ampliar y agregar las recomendaciones de la empresa. |
| Evidencias RSU | **Falta** | Incluir entrega a la empresa, recepción de recomendaciones y accesibilidad. |
| Bibliografía | Presente | Revisar formato APA 7 y orden alfabético. |
| Anexos | Parcial | Agregar anexo de evidencias RSU y pruebas. |
| PPT de sustentación | Pendiente | Crear `SustentaciónTI_Nombredelgrupo.ppt`. |
| Video de sustentación | Pendiente | MP4 o enlace, máximo 10 minutos, participación de los 5 integrantes. |
| Prototipo Java | Funcional | Login, permisos por rol y estilo visual implementados. Empaquetar y adjuntar scripts SQL. |

## 2. Falta obligatoria en el informe

### 2.1. Sección 3.9 Aplicativo

#### 3.9.1. Capturas de pantalla principales

Insertar figuras con número, título y nota. Se recomienda capturar el caso DIGESA con datos reales de los seeds, no tablas vacías.

| Figura | Pantalla | Qué debe mostrar |
|---|---|---|
| Figura 5 | Ventana principal / Alertas | Navegación y alerta `01-2026-DIGESA/MINSA` en estado `ACTIVA`. |
| Figura 6 | Productos y lotes | Producto `NAN Supreme Pro 2` y lote `LOT-NSP2-2511A`. |
| Figura 7 | Trazabilidad | Historial completo del lote: controles, desviaciones, alertas, distribuciones y retiro. |
| Figura 8 | Asociar alerta a lotes | Alerta asociada y lote en estado `OBSERVADO`. |
| Figura 9 | Retiros y recuperaciones | Retiro en proceso/cerrado y recuperaciones registradas. |
| Figura 10 | Reclamos y atenciones | Reclamo y historial de atención. |
| Figura 11 | Usuarios, roles y permisos | Roles y permisos asignados. |
| Figura 12 | Bitácora | Operaciones con fecha, usuario y entidad afectada. |

Si hay login, agregar una captura de la pantalla de autenticación antes de la Figura 5 (ya implementado).

#### 3.9.2. Descripción de la implementación al usuario final

Incluir un texto breve y práctico con:

- Requisitos: JDK, MySQL 8.0.16 o superior, Maven y sistema operativo.
- Instalación: ejecutar `database/schemas.sql`, luego `database/seeds.sql`.
- Configuración: variables `DB_URL`, `DB_USER` y `DB_PASSWORD`.
- Ejecución: comando Maven o instrucciones del IDE.
- Flujo de uso por rol: qué puede hacer el analista, el supervisor, el agente y el administrador.
- Alcance nacional: explicar que el sistema puede desplegarse en las sedes y puntos de venta del Perú.
- Accesibilidad e inclusión: navegación con teclado, etiquetas claras, contraste suficiente, textos legibles, estados que no dependan solo del color y mensajes comprensibles.
- Limitaciones: aplicación de escritorio con JDBC directo y sin portal para consumidores.

#### 3.9.3. Pruebas y formatos de validación

Describir los tipos de prueba aplicados y adjuntar evidencia. Como mínimo:

| Tipo | Qué validar |
|---|---|
| Unitaria | Reglas de negocio de services: fechas, duplicados, estados y cantidades. |
| Integración | DAO contra MySQL: insertar, buscar, actualizar y listar. |
| Sistema / UI | Flujo completo desde el panel hasta la base de datos. |
| Validación de datos | Campos obligatorios, formatos numéricos, fechas y longitudes. |
| Concurrencia | Asociación duplicada de alerta-lote y recuperaciones simultáneas. |
| Recuperación | Restauración de un respaldo y verificación de datos. |

Formato sugerido para la tabla de casos:

| ID | Tipo | Caso de prueba | Entrada | Resultado esperado | Resultado obtenido | Evidencia |
|---|---|---|---|---|---|---|
| CP-01 | Validación | Producto con código duplicado | Código existente | Mensaje de error, sin insertar | Conforme | Captura / log |
| CP-02 | Validación | Lote con vencimiento anterior a fabricación | Fechas inválidas | Rechazo de la operación | Conforme | Captura / log |
| CP-03 | Sistema | Asociar alerta a lote | Alerta activa + lote | Lote `OBSERVADO` y bitácora | Conforme | Captura |
| CP-04 | Sistema | Asociación duplicada | Misma alerta y lote | Rechazo por unicidad | Conforme | Captura / log |
| CP-05 | Sistema | Iniciar retiro | Alerta-lote observado | Retiro `EN_PROCESO` | Conforme | Captura |
| CP-06 | Validación | Recuperar más de lo enviado | Cantidad excedida | Rechazo de la operación | Conforme | Captura / log |
| CP-07 | Sistema | Cerrar retiro | Retiro en proceso | Lote `RETIRADO`, retiro `CERRADO` y bitácora | Conforme | Captura |
| CP-08 | Integración | Error durante una transacción | Falla simulada | `rollback` sin datos parciales | Conforme | Log |
| CP-09 | Seguridad | Usuario sin permiso intenta operar | Rol limitado | Acción bloqueada | Implementado (módulos y acciones ocultos/deshabilitados) | Captura |
| CP-10 | Recuperación | Restaurar respaldo | Copia de seguridad | Datos completos y consistentes | Pendiente | Acta / captura |

### 2.2. Conclusiones y recomendaciones

El Avance 3 tiene tres conclusiones y tres recomendaciones generales. Conviene complementarlas con:

- Las conclusiones ampliadas de `documentacion/ConclusionesRecomendaciones.md`.
- Las **recomendaciones brindadas por la empresa** objeto de análisis.
- La evidencia de haber entregado el trabajo a la empresa.
- Una conclusión explícita sobre el alcance nacional y la accesibilidad.

### 2.3. Evidencias RSU

Agregar un anexo con:

- Carta, constancia, correo o acta de entrega del trabajo a la empresa.
- Correo, acta o documento con las recomendaciones recibidas.
- Fotografías o capturas de la reunión de presentación, si existen.
- Explicación del alcance nacional o internacional del proyecto.
- Evidencia de las decisiones de accesibilidad e inclusión aplicadas en la interfaz.

### 2.4. Diagramas que la rúbrica exige y conviene verificar

- **Diagrama de casos de uso del sistema** con los cuatro actores y los CU-01 a CU-12.
- **Diagrama de arquitectura del sistema** con las tres capas, MVC y MySQL.
- **Diagrama conceptual de clases** con entidades, atributos y relaciones.
- Diagramas de realizaciones, secuencia y comunicación de los casos críticos.
- Figuras de 3.8.2 a 3.8.5 correctamente insertadas y referenciadas.

## 3. Falta o conviene corregir en el prototipo

- **Autenticación:** ✅ implementada con pantalla de login, validación de estado y cierre de sesión.
- **Autorización por rol:** ✅ los módulos se muestran u ocultan según CU-01..CU-12 y las acciones de escritura de alertas se deshabilitan para roles de solo consulta.
- **Usuario responsable:** ✅ los formularios toman el ID del usuario autenticado y lo bloquean.
- **Contraseñas:** ✅ se almacenan como hash SHA-256 y los campos usan `JPasswordField`. Mejora futura: migrar a BCrypt/Argon2 con sal.
- **Pruebas automatizadas:** pendiente; no existe carpeta `src/test`. Conviene agregar pruebas JUnit para services y DAO.
- **Empaquetado:** pendiente; generar un JAR ejecutable con dependencias o documentar claramente la ejecución desde IDE/Maven.
- **README:** ✅ reemplazado con instalación, configuración, ejecución, arquitectura y credenciales de prueba.
- **Compatibilidad:** el `pom.xml` usa Java 27, mientras el informe indica JDK 21 como mínimo; unificar la versión para evitar problemas en la exposición.
- **Respaldos:** documentar y probar el procedimiento de copia y restauración de MySQL.

## 4. Entregables de la plataforma

- Informe PDF: `ProyectoFinal_Nombredelgrupo.pdf`.
- Presentación: `SustentaciónTI_Nombredelgrupo.ppt`.
- Video de sustentación: MP4 o enlace, máximo 10 minutos, con los cinco integrantes.
- Prototipo Java: código fuente, scripts SQL, README y JAR o instrucciones de ejecución.
- Anexo RSU con evidencias de entrega y recomendaciones de la empresa.

## 5. Orden recomendado de trabajo

1. Completar 3.9.1, 3.9.2 y 3.9.3.
2. Agregar el anexo de evidencias RSU y las recomendaciones de la empresa.
3. Insertar los diagramas faltantes: casos de uso, arquitectura y conceptual.
4. ✅ Autenticación, autorización y manejo de contraseñas corregidos.
5. Agregar pruebas y evidencias de validación.
6. Empaquetar el prototipo y completar el README.
7. Preparar PPT y video de sustentación.
8. Revisar formato: Calibri 11, interlineado simple, APA 7, índice, numeración, figuras y tablas.
