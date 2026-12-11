-- --------------------------------------------------------
-- Host:                         127.0.0.1
-- Versión del servidor:         8.4.3 - MySQL Community Server - GPL
-- SO del servidor:              Win64
-- HeidiSQL Versión:             12.8.0.6908
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8 */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

-- Volcando estructura para tabla controldeasistencia.alumnos
CREATE TABLE IF NOT EXISTS `alumnos` (
  `id` int NOT NULL AUTO_INCREMENT,
  `carrera_id` int DEFAULT NULL,
  `itson_id` varchar(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `fecha_nacimiento` varchar(20) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `semestre` int DEFAULT '1',
  `adeudo` decimal(10,2) DEFAULT '0.00',
  `becado` tinyint(1) DEFAULT '0',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `password` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `itson_id` (`itson_id`),
  KEY `carrera_id` (`carrera_id`),
  CONSTRAINT `alumnos_ibfk_1` FOREIGN KEY (`carrera_id`) REFERENCES `carreras` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Volcando datos para la tabla controldeasistencia.alumnos: ~0 rows (aproximadamente)

-- Volcando estructura para tabla controldeasistencia.asistencias
CREATE TABLE IF NOT EXISTS `asistencias` (
  `id` int NOT NULL AUTO_INCREMENT,
  `matricula` varchar(20) NOT NULL,
  `alumno` varchar(100) NOT NULL,
  `materia` varchar(100) NOT NULL,
  `fecha` date NOT NULL,
  `estado` varchar(30) NOT NULL DEFAULT 'Asistencia',
  `motivo` varchar(200) DEFAULT '',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Volcando datos para la tabla controldeasistencia.asistencias: ~4 rows (aproximadamente)
INSERT INTO `asistencias` (`id`, `matricula`, `alumno`, `materia`, `fecha`, `estado`, `motivo`) VALUES
	(1, '00000251001', 'Jesus Ricardo Leon Ruiz', 'Base de Datos', '2026-12-11', 'Asistencia', ''),
	(2, '00000251002', 'Ana Sofia Morales', 'Estructura de datos', '2026-12-11', 'Falta', ''),
	(3, '00000251003', 'Carlos Eduardo Vega', 'Base de Datos', '2026-12-11', 'Falta', ''),
	(4, '00000278975', 'ricardo', 'Estructura de Datos', '2026-12-11', 'Justificada', 'se rompio una pierna');

-- Volcando estructura para tabla controldeasistencia.carreras
CREATE TABLE IF NOT EXISTS `carreras` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `campus` varchar(100) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Volcando datos para la tabla controldeasistencia.carreras: ~0 rows (aproximadamente)

-- Volcando estructura para tabla controldeasistencia.clases
CREATE TABLE IF NOT EXISTS `clases` (
  `id` int NOT NULL AUTO_INCREMENT,
  `materia_id` int DEFAULT NULL,
  `maestro_id` int DEFAULT NULL,
  `horario` varchar(50) NOT NULL,
  `numero_aula` varchar(20) NOT NULL,
  `dias_semana` varchar(40) NOT NULL,
  `costo` decimal(10,2) DEFAULT '0.00',
  `ciclo_escolar` varchar(30) NOT NULL,
  `modalidad` varchar(30) NOT NULL DEFAULT 'Presencial',
  PRIMARY KEY (`id`),
  KEY `materia_id` (`materia_id`),
  KEY `maestro_id` (`maestro_id`),
  CONSTRAINT `clases_ibfk_1` FOREIGN KEY (`materia_id`) REFERENCES `materias` (`id`) ON DELETE SET NULL,
  CONSTRAINT `clases_ibfk_2` FOREIGN KEY (`maestro_id`) REFERENCES `maestros` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Volcando datos para la tabla controldeasistencia.clases: ~3 rows (aproximadamente)
INSERT INTO `clases` (`id`, `materia_id`, `maestro_id`, `horario`, `numero_aula`, `dias_semana`, `costo`, `ciclo_escolar`, `modalidad`) VALUES
	(1, 1, 1, '08:00 - 09:30', 'LG0921', 'Lunes, Miercoles, Viernes', 0.00, 'Ago-Dic 2026', 'Presencial'),
	(2, 2, 2, '10:00 - 11:30', 'LG0921', 'Martes, Jueves', 0.00, 'Ago-Dic 2026', 'Presencial'),
	(3, 3, NULL, '10:00 - 11:30', 'LG0901', 'Lunes y Miércoles', 0.00, 'Ago-Dic 2026', 'Presencial');

-- Volcando estructura para tabla controldeasistencia.historial_correos
CREATE TABLE IF NOT EXISTS `historial_correos` (
  `id` int NOT NULL AUTO_INCREMENT,
  `destinatario` varchar(120) NOT NULL,
  `mensaje` text NOT NULL,
  `fecha_envio` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Volcando datos para la tabla controldeasistencia.historial_correos: ~6 rows (aproximadamente)
INSERT INTO `historial_correos` (`id`, `destinatario`, `mensaje`, `fecha_envio`) VALUES
	(1, 'putini123@gmail.com', 'no me acuerdo de la contra jeje', '2026-12-11 09:54:05'),
	(2, 'asdad@gmail.com', 'qweq', '2026-12-11 09:55:30'),
	(3, 'qwe@gmail.com', 'eqwe', '2026-12-11 11:08:03'),
	(4, 'asd@gmail.com', 'qowekllolol', '2026-12-11 11:57:38'),
	(5, 'qwe@gmail.com', 'olvide la contra ejje', '2026-12-11 11:58:44'),
	(6, '@gmail.comqwe', 'qe', '2026-12-11 12:21:37');

-- Volcando estructura para tabla controldeasistencia.maestros
CREATE TABLE IF NOT EXISTS `maestros` (
  `id` int NOT NULL AUTO_INCREMENT,
  `carrera_id` int DEFAULT NULL,
  `itson_id` varchar(20) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `correo` varchar(100) DEFAULT NULL,
  `telefono` varchar(20) DEFAULT NULL,
  `rfc` varchar(20) DEFAULT NULL,
  `password` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `itson_id` (`itson_id`),
  KEY `carrera_id` (`carrera_id`),
  CONSTRAINT `maestros_ibfk_1` FOREIGN KEY (`carrera_id`) REFERENCES `carreras` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Volcando datos para la tabla controldeasistencia.maestros: ~2 rows (aproximadamente)
INSERT INTO `maestros` (`id`, `carrera_id`, `itson_id`, `nombre`, `correo`, `telefono`, `rfc`, `password`) VALUES
	(1, NULL, '00000100101', 'Mario Alberto Dominguez Rovira', 'mario.dominguez@itson.edu.mx', '6221112233', 'DORM800101ABC', '1234'),
	(2, NULL, '00000100102', 'Laura Elena Mendoza Ruiz', 'laura.mendoza@itson.edu.mx', '6224445566', 'MERL850512XYZ', '1234');

-- Volcando estructura para tabla controldeasistencia.materias
CREATE TABLE IF NOT EXISTS `materias` (
  `id` int NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  `clave_materia` varchar(20) NOT NULL,
  `creditos` int NOT NULL DEFAULT '6',
  `horas_semana` int NOT NULL DEFAULT '4',
  `semestre` int NOT NULL DEFAULT '1',
  PRIMARY KEY (`id`),
  UNIQUE KEY `clave_materia` (`clave_materia`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

-- Volcando datos para la tabla controldeasistencia.materias: ~3 rows (aproximadamente)
INSERT INTO `materias` (`id`, `nombre`, `clave_materia`, `creditos`, `horas_semana`, `semestre`) VALUES
	(1, 'Estructura de Datos', 'ISW-301', 8, 5, 3),
	(2, 'Base de Datos', 'ISW-302', 8, 5, 3),
	(3, 'Estructura de Datos', 'ISW-303', 8, 5, 3);

/*!40103 SET TIME_ZONE=IFNULL(@OLD_TIME_ZONE, 'system') */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IFNULL(@OLD_FOREIGN_KEY_CHECKS, 1) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40111 SET SQL_NOTES=IFNULL(@OLD_SQL_NOTES, 1) */;
