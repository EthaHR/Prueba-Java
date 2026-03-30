-- SCRIPT OPTIMIZADO PARA PHPMyAdmin (SIN `VISIBLE`, CON CONSTRAINTS NOMBRADOS)

SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0;
SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0;
SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='STRICT_TRANS_TABLES,NO_ZERO_IN_DATE,NO_ZERO_DATE,ERROR_FOR_DIVISION_BY_ZERO,NO_ENGINE_SUBSTITUTION';

-- Crear y usar base de datos
CREATE DATABASE IF NOT EXISTS `universidad` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE `universidad`;

-- Tabla Profesion
CREATE TABLE IF NOT EXISTS `Profesion` (
  `CodigoProfesion` INT NOT NULL AUTO_INCREMENT,
  `NombreProfesion` VARCHAR(85) NOT NULL,
  `EstadoProfesion` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`CodigoProfesion`),
  UNIQUE (`NombreProfesion`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Docente
CREATE TABLE IF NOT EXISTS `Docente` (
  `CodigoDocente` INT NOT NULL AUTO_INCREMENT,
  `Dni` CHAR(8) NOT NULL,
  `Apellidos` VARCHAR(80) NOT NULL,
  `Nombres` VARCHAR(80) NOT NULL,
  `FechaNacimiento` DATE NOT NULL,
  `LugarProcedencia` VARCHAR(80) NOT NULL,
  `Telefono1` VARCHAR(15) NOT NULL,
  `Telefono2` VARCHAR(15),
  `Correo` VARCHAR(80) NOT NULL,
  `EstadoDocente` TINYINT(1) NOT NULL DEFAULT 1,
  `CodigoProfesion` INT NOT NULL,
  PRIMARY KEY (`CodigoDocente`),
  UNIQUE (`Dni`, `Correo`, `Telefono1`),
  INDEX (`CodigoProfesion`),
  CONSTRAINT `fk_Docente_Profesion` FOREIGN KEY (`CodigoProfesion`)
    REFERENCES `Profesion` (`CodigoProfesion`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Ciclo
CREATE TABLE IF NOT EXISTS `Ciclo` (
  `CodigoCiclo` INT NOT NULL AUTO_INCREMENT,
  `NombreCiclo` VARCHAR(20) NOT NULL,
  PRIMARY KEY (`CodigoCiclo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Facultad
CREATE TABLE IF NOT EXISTS `Facultad` (
  `CodigoFacultad` INT NOT NULL AUTO_INCREMENT,
  `NombreFacultad` VARCHAR(85) NOT NULL,
  `EstadoFacultad` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`CodigoFacultad`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla EscuelaProfesional
CREATE TABLE IF NOT EXISTS `EscuelaProfesional` (
  `CodigoEscuela` INT NOT NULL AUTO_INCREMENT,
  `NombreEscuela` VARCHAR(85) NOT NULL,
  `CodigoFacultad` INT NOT NULL,
  `EstadoEscuelaProfesional` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`CodigoEscuela`),
  INDEX (`CodigoFacultad`),
  CONSTRAINT `fk_Escuela_Facultad` FOREIGN KEY (`CodigoFacultad`)
    REFERENCES `Facultad` (`CodigoFacultad`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Curso
CREATE TABLE IF NOT EXISTS `Curso` (
  `CodigoCurso` INT NOT NULL AUTO_INCREMENT,
  `NombreCurso` VARCHAR(85) NOT NULL,
  `CodigoEscuela` INT NOT NULL,
  PRIMARY KEY (`CodigoCurso`),
  INDEX `fk_Curso_Escuela_idx` (`CodigoEscuela`),
  CONSTRAINT `fk_Curso_Escuela` FOREIGN KEY (`CodigoEscuela`)
    REFERENCES `EscuelaProfesional` (`CodigoEscuela`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Semestre
CREATE TABLE IF NOT EXISTS `Semestre` (
  `CodigoSemestre` INT NOT NULL AUTO_INCREMENT,
  `NombreSemestre` VARCHAR(30) NOT NULL,
  PRIMARY KEY (`CodigoSemestre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla PlanEstudios
CREATE TABLE IF NOT EXISTS `PlanEstudios` (
  `CodigoPlanEstudios` INT NOT NULL AUTO_INCREMENT,
  `CodigoEscuela` INT NOT NULL,
  `CodigoCurso` INT NOT NULL,
  `CodigoCiclo` INT NOT NULL,
  `CodigoSemestre` INT NOT NULL,
  `HorasTeoricas` DECIMAL(5,2) NOT NULL,
  `HorasPracticas` DECIMAL(5,2) NOT NULL,
  `HorasLaboratorio` DECIMAL(5,2) NOT NULL,
  `Creditos` DECIMAL(5,2) NOT NULL,
  `HorasSemal` DECIMAL(5,2) NOT NULL,
  `TotalHoras` DECIMAL(5,2) NOT NULL,
  `Anotaciones` VARCHAR(150),
  `EstadoPlanEstudios` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`CodigoPlanEstudios`),
  INDEX (`CodigoCurso`),
  INDEX (`CodigoCiclo`),
  INDEX (`CodigoEscuela`),
  INDEX (`CodigoSemestre`),
  CONSTRAINT `fk_Plan_Curso` FOREIGN KEY (`CodigoCurso`) REFERENCES `Curso` (`CodigoCurso`),
  CONSTRAINT `fk_Plan_Ciclo` FOREIGN KEY (`CodigoCiclo`) REFERENCES `Ciclo` (`CodigoCiclo`),
  CONSTRAINT `fk_Plan_Escuela` FOREIGN KEY (`CodigoEscuela`) REFERENCES `EscuelaProfesional` (`CodigoEscuela`),
  CONSTRAINT `fk_Plan_Semestre` FOREIGN KEY (`CodigoSemestre`) REFERENCES `Semestre` (`CodigoSemestre`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Sede
CREATE TABLE IF NOT EXISTS `Sede` (
  `CodigoSede` INT NOT NULL AUTO_INCREMENT,
  `NombreSede` VARCHAR(80) NOT NULL,
  `EstadoSede` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`CodigoSede`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla CargaAcademica
CREATE TABLE IF NOT EXISTS `CargaAcademica` (
  `IdCarga` INT NOT NULL AUTO_INCREMENT,
  `CodigoDocente` INT NOT NULL,
  `CodigoPlanEstudios` INT NOT NULL,
  `CodigoSede` INT NOT NULL,
  `HTeoricas` DECIMAL(5,2) NOT NULL,
  `HPracticas` DECIMAL(5,2) NOT NULL,
  `HLaboratorio` DECIMAL(5,2) NOT NULL,
  `CantidadCreditos` DECIMAL(5,2) NOT NULL,
  `HSemanal` DECIMAL(5,2) NOT NULL,
  `THoras` DECIMAL(5,2) NOT NULL,
  `Observaciones` VARCHAR(150),
  `EstadoCargaAcademica` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`IdCarga`),
  INDEX (`CodigoDocente`),
  INDEX (`CodigoPlanEstudios`),
  INDEX (`CodigoSede`),
  CONSTRAINT `fk_Carga_Docente` FOREIGN KEY (`CodigoDocente`) REFERENCES `Docente` (`CodigoDocente`),
  CONSTRAINT `fk_Carga_Plan` FOREIGN KEY (`CodigoPlanEstudios`) REFERENCES `PlanEstudios` (`CodigoPlanEstudios`),
  CONSTRAINT `fk_Carga_Sede` FOREIGN KEY (`CodigoSede`) REFERENCES `Sede` (`CodigoSede`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Cargo
CREATE TABLE IF NOT EXISTS `Cargo` (
  `CodigoCargo` INT NOT NULL AUTO_INCREMENT,
  `NombreCargo` VARCHAR(85) NOT NULL,
  `EstadoCargo` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`CodigoCargo`),
  UNIQUE (`NombreCargo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Tabla Usuario
CREATE TABLE IF NOT EXISTS `Usuario` (
  `IdUsuario` INT NOT NULL AUTO_INCREMENT,
  `Codigo` VARCHAR(15) NOT NULL,
  `Password` VARCHAR(255) NOT NULL,
  `CodigoCargo` INT NOT NULL,
  `EstadoUsuario` TINYINT(1) NOT NULL DEFAULT 1,
  PRIMARY KEY (`IdUsuario`),
  UNIQUE (`Codigo`),
  INDEX (`CodigoCargo`),
  CONSTRAINT `fk_Usuario_Cargo` FOREIGN KEY (`CodigoCargo`) REFERENCES `Cargo` (`CodigoCargo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Restaurar configuraciones
SET SQL_MODE=@OLD_SQL_MODE;
SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS;
SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS;


-- Facultades principales de una universidad
INSERT INTO Facultad (NombreFacultad) VALUES 
('Facultad de Ingeniería'),
('Facultad de Ciencias de la Salud'),
('Facultad de Ciencias Administrativas y Contables'),
('Facultad de Derecho y Ciencias Políticas'),
('Facultad de Educación y Humanidades');


-- Escuelas para Facultad de Ingeniería (CodigoFacultad = 1)
INSERT INTO EscuelaProfesional (NombreEscuela, CodigoFacultad) VALUES
('Ingeniería de Sistemas e Informática', 1),
('Ingeniería Industrial', 1),
('Ingeniería Civil', 1),
('Ingeniería Electrónica', 1);

-- Escuelas para Facultad de Ciencias de la Salud (CodigoFacultad = 2)
INSERT INTO EscuelaProfesional (NombreEscuela, CodigoFacultad) VALUES
('Enfermería', 2),
('Medicina Humana', 2),
('Tecnología Médica', 2);

-- Escuelas para Facultad de Ciencias Administrativas y Contables (CodigoFacultad = 3)
INSERT INTO EscuelaProfesional (NombreEscuela, CodigoFacultad) VALUES
('Contabilidad', 3),
('Administración de Empresas', 3),
('Negocios Internacionales', 3);

-- Escuelas para Facultad de Derecho y Ciencias Políticas (CodigoFacultad = 4)
INSERT INTO EscuelaProfesional (NombreEscuela, CodigoFacultad) VALUES
('Derecho', 4),
('Ciencias Políticas y Gobernabilidad', 4);

-- Escuelas para Facultad de Educación y Humanidades (CodigoFacultad = 5)
INSERT INTO EscuelaProfesional (NombreEscuela, CodigoFacultad) VALUES
('Educación Inicial', 5),
('Educación Primaria', 5),
('Psicología', 5);


-- Cursos del área de Ingeniería de Sistemas e Informática (CodigoEscuela = 15)
INSERT INTO Curso (NombreCurso, CodigoEscuela) VALUES
('Matemática Discreta', 15),
('Lógica de Programación', 15),
('Fundamentos de Programación', 15),
('Estructura de Datos', 15),
('Programación Orientada a Objetos', 15),
('Algoritmos y Complejidad', 15),
('Base de Datos I', 15),
('Base de Datos II', 15),
('Sistemas Operativos', 15),
('Arquitectura de Computadoras', 15),
('Ingeniería de Software I', 15),
('Ingeniería de Software II', 15),
('Redes de Computadoras I', 15),
('Redes de Computadoras II', 15),
('Seguridad Informática', 15),
('Desarrollo Web', 15),
('Desarrollo de Aplicaciones Móviles', 15),
('Inteligencia Artificial', 15),
('Gestión de Proyectos de Software', 15),
('Sistemas Distribuidos', 15),
('Minería de Datos', 15),
('Computación en la Nube', 15),
('Auditoría de Sistemas', 15),
('Arquitectura de Software', 15),
('Taller de Tesis I', 15),
('Taller de Tesis II', 15);

--CRUD PARA LA TABLA FACULTAD