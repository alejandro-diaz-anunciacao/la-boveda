DROP DATABASE IF EXISTS la_boveda;
CREATE DATABASE la_boveda;
USE la_boveda;

CREATE TABLE lanzamientos(
	id INT AUTO_INCREMENT PRIMARY KEY,
	nombre VARCHAR(100) NOT NULL,
	fecha_lanzamiento DATE,
	genero VARCHAR(50),
	isrc VARCHAR(12) UNIQUE,
	portada_ruta VARCHAR(255),
	duracion_minutos DOUBLE,
	ingresos DECIMAL(15, 2)
);