# 🎵 LA BÓVEDA - Gestión de Lanzamientos Musicales

**La Bóveda** es una aplicación de escritorio desarrollada en **Java Swing** que permite a sellos discográficos o artistas independientes gestionar su catálogo de lanzamientos de forma profesional.

La aplicación conecta con una base de datos **MySQL** para almacenar información crítica como códigos ISRC, ingresos, fechas de lanzamiento y portadas de álbumes.

---

## ✨ Características Principales

* **Interfaz Moderna:** Uso de layouts avanzados (`BorderLayout`, `GridLayout`) para un diseño limpio y adaptable.
* **Gestión de Arte:** Selección y previsualización de portadas de álbumes en tiempo real.
* **Visualización en Tabla:** Los registros incluyen una miniatura de la carátula para una identificación rápida.
* **CRUD Completo:** * **Crear:** Registro de nuevos lanzamientos con validación de datos.
    * **Leer:** Listado automático desde la base de datos al iniciar.
    * **Eliminar:** Borrado con ventana de confirmación de seguridad.
    * **Modificar:** (Próximamente) Edición de registros existentes.
* **Estética Profesional:** Botones con código de colores funcionales (Verde para guardar, Rojo para borrar, Azul para modificar).

---

## 🛠️ Tecnologías Utilizadas

* **Lenguaje:** Java 17+
* **Interfaz Gráfica:** Java Swing
* **Base de Datos:** MySQL
* **Persistencia:** JDBC (Java Database Connectivity)
* **Librería de Look & Feel:** FlatLaf (Dark Mode)

---

## 📸 Capturas de Pantalla

> *(Aquí puedes insertar una captura de tu programa ejecutándose)*
> ![Main Interface](https://via.placeholder.com/800x450?text=Preview+La+Bóveda)

---

## 🚀 Instalación y Configuración

### 1. Base de Datos
Ejecuta el siguiente script en tu servidor MySQL para crear la estructura necesaria:

```sql
CREATE DATABASE laboveda;
USE laboveda;

CREATE TABLE lanzamientos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    fecha_lanzamiento DATE,
    genero VARCHAR(50),
    isrc VARCHAR(12) UNIQUE,
    portada_ruta VARCHAR(255),
    duracion_minutos DOUBLE,
    ingresos DECIMAL(15, 2)
);