# Sistema de Ventas y Emisión de Boletas — Drywall

Aplicación de consola desarrollada en **Java** para la gestión comercial de materiales de construcción en seco (Drywall), permitiendo el registro de clientes, consulta de catálogo de productos y emisión de comprobantes de venta con cálculo automático de impuestos.

---

## Funcionalidades Principales

* **Registro de Clientes:** Almacenamiento en memoria de clientes con nombre completo, RUC, DNI y dirección fiscal (capacidad de hasta 10 clientes por sesión).
* **Catálogo de Materiales Drywall:** Listado precargado de 10 productos especializados (placas de yeso, Superboard, perfiles metálicos, montantes, canales y coberturas) con código identificador y precio unitario en soles (`S/`).
* **Emisión de Boletas Correlativas:** Generación automática de series (`F001`, `F002`, `F003`), selección de cliente registrado, búsqueda de productos por código y armado de carrito de compra con múltiples ítems.
* **Cálculo Tributario Automático:** Obtención dinámica de importes por producto, subtotal de venta, cálculo de **IGV (18%)** y total general.
* **Comprobante Formateado en Consola:** Impresión estructurada de la boleta con fecha actual (`LocalDate`), datos del cliente, detalle de cantidades y totales.

---

## Estructura del Proyecto

```text
Java/Sistema-Ventas-Drywall/
├── src/
│   └── sistemadeventas/
│       └── Sistemadeventas.java    # Lógica principal, catálogo, validaciones y menú de consola
│
└── README.md
```

---

## Conceptos Técnicos Aplicados

* **Estructuras de Datos Estáticas:** Uso de arreglos unidimensionales paralelos para gestionar catálogos de productos, cartera de clientes y detalle de compra.
* **Control de Flujo y Validaciones:** Estructuras iterativas (`do-while`, `for`), búsqueda secuencial por código de producto, control de límites de emisión y expresiones `switch` modernas (`case ->`).
* **Manejo de Fechas y Formateo:** Uso de `java.time.LocalDate` para el registro automático de fecha de emisión y `String.format` para códigos correlativos y precisión decimal en montos monetarios.

---

## Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 14 o superior)
* **IDE:** Apache NetBeans

---

## Instalación y Ejecución

1. Clona el repositorio o descarga la carpeta `Sistema-Ventas-Drywall`:
   ```bash
   git clone https://github.com
   ```
2. Abre el proyecto en **NetBeans** (o compila directamente desde terminal):
   ```bash
   javac src/sistemadeventas/Sistemadeventas.java
   java -cp src sistemadeventas.Sistemadeventas
   ```
3. Selecciona la opción **1** para registrar al menos un cliente y luego la opción **2** para generar una boleta de venta.

