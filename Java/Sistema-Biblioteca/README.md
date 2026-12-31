# Sistema de Gestión de Biblioteca y Control de Préstamos

Aplicación de escritorio desarrollada en **Java (Ant)** con persistencia en **PostgreSQL**, diseñada para administrar el catálogo bibliográfico, el control automático de inventario mediante triggers y el ciclo de vida de préstamos y devoluciones.

---

## Funcionalidades Principales

* **Gestión de Catálogo de Libros:** Registro, consulta general, búsqueda por título, actualización de existencias y eliminación controlada de libros con validación de ISBN único.
* **Control de Préstamos Correlativos:** Generación automática de códigos de préstamo (`PR-001`, `PR-002`...) con validación previa de disponibilidad en inventario y cálculo de fecha estimada de devolución.
* **Gestión de Devoluciones:** Registro de retorno de ejemplares y cambio de estado de `ACTIVO` a `DEVUELTO`.
* **Automatización de Stock en Base de Datos:** Descuento y reposición automática de ejemplares disponibles mediante triggers en PostgreSQL al insertar o actualizar préstamos.
* **Consultas Relacionales:** Visualización detallada de préstamos combinando información del lector y título del libro mediante funciones almacenadas con `INNER JOIN`.

---

## Arquitectura y Estructura del Proyecto

El sistema sigue una arquitectura en capas aplicando Programación Orientada a Objetos, principios **SOLID** y patrones de diseño:

```text
Java/Sistema-Biblioteca/
├── src/
│   ├── config/                       # Configuración de BD y script SQL
│   │   ├── ConexionDB.java           # Conexión JDBC (Patrón Singleton)
│   │   └── database.sql              # Tablas, Trigger y Función PL/pgSQL
│   │
│   ├── model/                        # Entidades y enumeraciones del dominio
│   │   ├── CategoriaLibro.java
│   │   ├── EstadoPrestamo.java
│   │   ├── Libro.java
│   │   └── Prestamo.java
│   │
│   ├── repository/                   # Capa de acceso a datos (Patrón Repository)
│   │   ├── CrudRepository.java
│   │   ├── LibroRepository.java
│   │   ├── LibroRepositoryImpl.java
│   │   ├── PrestamoRepository.java
│   │   └── PrestamoRepositoryImpl.java
│   │
│   ├── service/                      # Capa de lógica de negocio (Patrón Facade)
│   │   └── BibliotecaFacade.java
│   │
│   ├── view/                         # Interfaz de consola
│   │   └── MenuConsola.java
│   │
│   └── sistemabiblioteca/            # Punto de entrada de la aplicación
│       └── SistemaBiblioteca.java
│
└── README.md
```

> **Nota sobre la Base de Datos:** El script SQL (`database.sql`) que contiene la definición de tablas, restricciones `CHECK`, el trigger `trg_control_stock` y la función `fn_listar_prestamos_detalle` se encuentra dentro de **`src/config/`**.

---

## Patrones de Diseño y Principios SOLID Aplicados

* **Singleton (`ConexionDB`):** Mantiene una única instancia activa de conexión JDBC hacia PostgreSQL.
* **Repository (`LibroRepository`, `PrestamoRepository` y sus implementaciones):** Desacopla las sentencias SQL (`PreparedStatement`) y llamadas a funciones almacenadas de las reglas de negocio.
* **Facade (`BibliotecaFacade`):** Coordina las validaciones entre el catálogo de libros y el registro de préstamos ofreciendo una interfaz unificada a la vista.
* **Principios SOLID:**
  * **SRP (Responsabilidad Única):** Separación estricta entre entidades, persistencia, reglas de negocio e interfaz de usuario.
  * **ISP (Segregación de Interfaces):** Uso de la interfaz genérica `CrudRepository<T, ID>` e interfaces especializadas por entidad.
  * **DIP (Inversión de Dependencias):** `BibliotecaFacade` recibe las abstracciones de los repositorios mediante inyección de dependencias en `SistemaBiblioteca.java`.

---

## Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 8+)
* **IDE:** Apache NetBeans (Proyecto Java with Ant)
* **Base de Datos:** PostgreSQL (administrado con pgAdmin)
* **Conectividad:** JDBC (`postgresql-42.7.x.jar`)

---

## Instalación y Ejecución

1. **Configurar la Base de Datos:**
   * Abre **pgAdmin** y crea una base de datos llamada `bd_biblioteca`.
   * Abre el **Query Tool** sobre `bd_biblioteca` y ejecuta el script ubicado en **`src/config/database.sql`** para crear las tablas, el trigger de stock y la función de consulta.

2. **Configurar Credenciales:**
   * Abre `src/config/ConexionDB.java` y actualiza `URL`, `USER` y `PASS` con las credenciales de tu servidor local de PostgreSQL.

3. **Ejecutar en NetBeans:**
   * Abre el proyecto en **NetBeans** y verifica que el driver JDBC de PostgreSQL (`.jar`) esté agregado en **Libraries**.
   * Ejecuta la clase principal `SistemaBiblioteca.java` e interactúa desde la consola.

