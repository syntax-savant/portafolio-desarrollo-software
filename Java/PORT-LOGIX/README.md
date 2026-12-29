# 🚢 PORT-LOGIX — Sistema de Gestión Portuaria y Logística

Sistema desarrollado en **Java** orientado a la gestión integral de operaciones portuarias, control aduanero y logística de contenedores. El proyecto implementa **estructuras de datos lineales y no lineales desde cero** (sin depender de colecciones predefinidas de Java) para optimizar el almacenamiento, búsqueda, despacho e inspección de carga marítima y terrestre.

---

## 🎯 Funcionalidades Principales

* **Gestión de Buques y Contenedores:** Registro, consulta y seguimiento de buques en puerto y su carga asociada.
* **Control de Patio y Bloques de Carga:** Organización de contenedores en zonas de almacenamiento y apilamiento mediante lógica LIFO.
* **Despacho Terrestre:** Administración de turnos y atención de camiones de transporte de carga bajo lógica FIFO.
* **Inspección Aduanera Rotativa:** Asignación cíclica de puntos de control y agentes aduaneros para trámites e inspecciones.
* **Catálogo e Indexación Rápida:** Búsqueda eficiente de inventario y registros logísticos mediante árboles binarios balanceados.

---

## 🏗️ Arquitectura del Proyecto

El código está organizado siguiendo una separación modular por paquetes dentro de `src/`:

```text
src/
├── model/                        # Entidades del dominio portuario
│   ├── AgenteAduanero.java
│   ├── Buque.java
│   ├── Contenedor.java
│   ├── InventarioCarga.java
│   └── TramiteAduanero.java
│
├── structures/                   # Estructuras de datos implementadas desde cero
│   ├── ArbolAVL.java             # Árbol balanceado para búsquedas rápidas
│   ├── ArbolCatalogoABB.java     # Árbol Binario de Búsqueda (ABB) para catálogo
│   ├── ColaCamiones.java         # Cola (FIFO) para atención de camiones
│   ├── GestionPuerto.java        # Lógica central y coordinación de estructuras
│   ├── ListaCircularInspeccion.java # Lista circular para rotación de inspecciones
│   ├── ListaContenedor.java      # Lista enlazada simple de contenedores
│   ├── ListaDobleBuque.java      # Lista doblemente enlazada de buques
│   ├── PatioContenedores.java    # Gestión de zonas del patio portuario
│   ├── PilaBloqueCarga.java      # Pila (LIFO) para apilamiento de contenedores
│   └── Nodo*.java                # Nodos especializados para cada estructura
│
├── view/                         # Interfaz de usuario
│   └── MenuConsola.java          # Menú interactivo por consola
│
└── port/logix/                   # Punto de entrada de la aplicación
    └── PortLogix.java            # Clase principal (main)
```

---

## 🧠 Estructuras de Datos Aplicadas

| Estructura | Clase Principal | Aplicación en el Sistema |
| :--- | :--- | :--- |
| **Lista Doblemente Enlazada** | `ListaDobleBuque` | Navegación bidireccional y control de buques atracados. |
| **Lista Enlazada Simple** | `ListaContenedor` | Registro dinámico de contenedores activos. |
| **Lista Circular** | `ListaCircularInspeccion` | Turnos rotativos en puntos de control aduanero. |
| **Pila (LIFO)** | `PilaBloqueCarga` | Apilamiento y desapilamiento vertical de bloques de carga. |
| **Cola (FIFO)** | `ColaCamiones` | Atención por orden de llegada para camiones de despacho. |
| **Árbol Binario de Búsqueda** | `ArbolCatalogoABB` | Clasificación y consulta ordenada del catálogo de carga. |
| **Árbol AVL** | `ArbolAVL` | Búsqueda balanceada de alto rendimiento ($O(\log n)$). |

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java (JDK 8+)
* **IDE:** Apache NetBeans
* **Paradigma:** Programación Orientada a Objetos (POO) y Estructuras de Datos

---

## 🚀 Cómo Ejecutar el Proyecto

1. Clona el repositorio o descarga la carpeta `PORT-LOGIX`:
   ```bash
   git clone https://github.com
   ```
2. Abre el proyecto en **NetBeans** (o cualquier IDE compatible con Java).
3. Ejecuta la clase principal ubicada en `src/port/logix/PortLogix.java`.
4. Interactúa con las opciones del sistema a través de la consola (`MenuConsola`).
