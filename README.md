# Sistema de Trazabilidad Nestlé

Prototipo de escritorio en Java (Swing + JDBC) para la trazabilidad de lotes,
alertas sanitarias, distribución y retiro preventivo de producto. El caso central
es el retiro de **NAN Supreme Pro 2** asociado al comunicado **01-2026-DIGESA/MINSA**.

La aplicación implementa una arquitectura **N-Capas** complementada con **MVC**,
**DAO** y **Service Layer**:

```
Vista (Swing) → Controller → Service → DAO → MySQL
```

## Requisitos

- Java 27 (JDK)
- Maven 3.9+
- MySQL 8+ (probado con MySQL 9.x)

## Base de datos

1. Crear la base de datos:

   ```sql
   CREATE DATABASE nestle_trazabilidad CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
   ```

2. Ejecutar, en este orden:

   ```text
   database/schemas.sql
   database/seeds.sql
   ```

   `seeds.sql` carga 5 usuarios, 4 roles, los permisos CU-01..CU-12,
   productos, lotes y datos de ejemplo del caso DIGESA.

3. Definir las variables de entorno (obligatorias):

   | Variable      | Ejemplo                                                        |
   |---------------|----------------------------------------------------------------|
   | `DB_URL`      | `jdbc:mysql://localhost:3306/nestle_trazabilidad?useSSL=false` |
   | `DB_USER`     | `root`                                                         |
   | `DB_PASSWORD` | `tu_contraseña`                                                |

   En PowerShell (sesión actual):

   ```powershell
   $env:DB_URL = "jdbc:mysql://localhost:3306/nestle_trazabilidad?useSSL=false"
   $env:DB_USER = "root"
   $env:DB_PASSWORD = "tu_contraseña"
   ```

## Ejecución

```bash
mvn clean compile
mvn exec:java -Dexec.mainClass="com.nestle.trazabilidad.Main"
```

También se puede ejecutar `Main` directamente desde el IDE.

## Credenciales de prueba

Todas las contraseñas de los datos semilla son **`123456`** (almacenadas como hash SHA-256).

| Usuario        | Rol                      | Permisos principales              |
|----------------|--------------------------|-----------------------------------|
| `rcabanillas`  | Administrador            | CU-01 .. CU-12                    |
| `panaya`       | Analista de Calidad      | CU-01..CU-07, CU-09, CU-11        |
| `jsalazar`     | Analista de Calidad      | CU-01..CU-07, CU-09, CU-11        |
| `cbuendia`     | Supervisor de Distribución | CU-03, CU-08, CU-09             |
| `yespinoza`    | Agente de Consumidor     | CU-03, CU-10, CU-11               |

## Seguridad

- Autenticación contra la tabla `Usuarios` con contraseña **SHA-256**.
- Solo se permite el ingreso de usuarios con estado `ACTIVO`.
- Los permisos CU-01..CU-12 se cargan desde `RolesPermisos` y se usan para
  mostrar u ocultar cada módulo del menú lateral.
- El identificador del usuario autenticado se precarga y bloquea en los
  formularios, de modo que las operaciones y la bitácora quedan asociadas a la
  sesión activa.
- El cierre de sesión vuelve a la pantalla de login.

## Estructura del proyecto

```
src/main/java/com/nestle/trazabilidad/
├── Main.java                 # Arranque: aplica el tema y muestra el login
├── config/                   # Conexión JDBC y configuración
├── controller/               # Controllers (MVC) y control de acceso
├── dao/                      # Interfaces DAO
│   └── implementaciones/     # Implementaciones JDBC
├── entity/                   # Entidades del dominio
├── security/                 # Hash SHA-256 y sesión activa
├── service/                  # Reglas de negocio, transacciones y fábrica
└── view/
    ├── LoginView.java        # Pantalla de inicio de sesión
    ├── VentanaPrincipal.java # Ventana con menú lateral y paneles
    ├── VistaUtil.java        # Utilidades de formularios y tablas
    ├── estilo/               # Tema visual, botones y colores
    └── paneles/              # 11 paneles de los casos de uso
database/
├── schemas.sql               # 17 tablas
└── seeds.sql                 # Datos de prueba
```

## Casos de uso cubiertos

CU-01 Registrar producto · CU-02 Registrar lote · CU-03 Consultar trazabilidad ·
CU-04 Control de calidad · CU-05 Registrar desviación · CU-06 Alerta sanitaria ·
CU-07 Asociar alerta a lotes · CU-08 Distribución · CU-09 Retiro de producto ·
CU-10 Registrar reclamo · CU-11 Atender reclamo · CU-12 Administrar usuarios.
