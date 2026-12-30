
# Sistema de Gestión de Turnos y Órdenes de Atención

Aplicación de escritorio en **Java (Ant)** con persistencia en **PostgreSQL**, diseñada para gestionar el flujo de atención al cliente, control de cola en espera y programación de entregas en negocios de servicios (soporte técnico, talleres, clínicas, módulos de atención, entre otros).

---

## Funcionalidades Principales

* **Generación de Turnos Correlativos:** Asignación automática de códigos únicos (`T-001`, `T-002`...) con registro de cliente, servicio requerido, estado inicial y programación de entrega.
* **Gestión de Cola (FIFO):** Llamado automático del siguiente turno en espera según su orden de llegada.
* **Control de Ciclo de Vida:** Administración de estados del turno (`PENDIENTE`, `EN_ATENCION`, `ATENDIDO`, `CANCELADO`).
* **Consultas y Filtros:** Listado general de registros y filtrado dinámico por estado actual.
* **CRUD Completo:** Edición de datos del cliente/servicio y eliminación de registros directamente sobre PostgreSQL.

---

## Arquitectura y Estructura del Proyecto

El proyecto aplica separación por capas, principios **SOLID** y patrones de diseño empresariales:

```text
Java/Sistema-Turnos/
├── src/
│   ├── Service/                      # Capa de lógica de negocio (Patrón Facade)
│   │   └── TurnoFacade.java
│   │
│   └── com/turnos/
│       ├── config/                   # Configuración de BD y script SQL
│       │   ├── ConexionDB.java       # Conexión JDBC (Patrón Singleton)
│       │   └── database.sql          # Script de creación de tablas en PostgreSQL
│       │
│       ├── model/                    # Entidades y enumeraciones del dominio
│       │   ├── EstadoTurno.java
│       │   └── Turno.java
│       │
│       ├── repository/               # Capa de acceso a datos (Patrón Repository)
│       │   ├── CrudRepository.java
│       │   ├── TurnoRepository.java
│       │   └── TurnoRepositoryImpl.java
│       │
│       ├── view/                     # Interfaz de interacción con el usuario
│       │   └── MenuConsola.java
│       │
│       └── main/                     # Punto de entrada de la aplicación
│           └── Main.java
│
└── README.md
```

> **Nota sobre la Base de Datos:** El script SQL (`database.sql`) necesario para generar la estructura de tablas en PostgreSQL se encuentra alojado directamente dentro de la carpeta **`src/com/turnos/config/`** junto a la clase de conexión `ConexionDB.java`.

---

## Patrones de Diseño y Principios SOLID Aplicados

* **Singleton (`ConexionDB`):** Garantiza una única instancia activa de conexión JDBC hacia PostgreSQL durante toda la ejecución.
* **Repository (`TurnoRepository` / `TurnoRepositoryImpl`):** Desacopla las consultas SQL (`PreparedStatement`) de la lógica de negocio.
* **Facade (`TurnoFacade`):** Centraliza y simplifica las operaciones del subsistema de turnos hacia la interfaz de usuario.
* **Principios SOLID:**
  * **SRP (Responsabilidad Única):** Separación clara entre modelos, acceso a datos, lógica y vista.
  * **ISP (Segregación de Interfaces):** Interfaz genérica `CrudRepository<T, ID>` reutilizable.
  * **DIP (Inversión de Dependencias):** Las capas superiores dependen de abstracciones (`TurnoRepository`) mediante inyección de dependencias.

---

## Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 8+)
* **IDE:** Apache NetBeans (Proyecto Java with Ant)
* **Base de Datos:** PostgreSQL (administrado con pgAdmin)
* **Conectividad:** JDBC (`postgresql-42.7.x.jar`)

---

## Instalación y Ejecución

1. **Configurar la Base de Datos:**
   * Abre **pgAdmin** y crea una base de datos llamada `bd_turnos`.
   * Abre el **Query Tool** sobre `bd_turnos` y ejecuta el contenido del archivo **`src/com/turnos/config/database.sql`** para crear la tabla `turnos`.

2. **Configurar Credenciales:**
   * Abre `src/com/turnos/config/ConexionDB.java` y ajusta las constantes `URL`, `USER` y `PASS` según tu servidor local de PostgreSQL.

3. **Ejecutar en NetBeans:**
   * Abre el proyecto en **NetBeans** y verifica que el driver JDBC de PostgreSQL (`.jar`) esté añadido en **Libraries**.
   * Ejecuta la clase principal `Main.java` y opera el sistema desde la consola.
