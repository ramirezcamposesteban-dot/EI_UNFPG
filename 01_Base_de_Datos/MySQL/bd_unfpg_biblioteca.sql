CREATE DATABASE IF NOT EXISTS bd_unfpg_biblioteca CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE bd_unfpg_biblioteca;

CREATE TABLE libro(
codlib INT PRIMARY KEY AUTO_INCREMENT,
    isbnlib VARCHAR(20) NULL,
    titlib VARCHAR(200) NOT NULL,
    autlib VARCHAR(150) NOT NULL,
    deslib VARCHAR(300) NULL,
    estlib BIT NOT NULL DEFAULT 1,
    codcatl INT NOT NULL,
    codedi INT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE ejemplarlibro(
codeje INT PRIMARY KEY AUTO_INCREMENT,
    codlib INT NOT NULL,
    codejemplar VARCHAR(50) NOT NULL UNIQUE,
    estadoeje VARCHAR(30) NOT NULL DEFAULT 'DISPONIBLE',
    esteje BIT NOT NULL DEFAULT 1,
    FOREIGN KEY (codlib) REFERENCES libro(codlib),
    CHECK (estadoeje IN ('DISPONIBLE','PRESTADO','PERDIDO','MANTENIMIENTO'))
) ENGINE=InnoDB;

CREATE TABLE prestamolibro(
numpre INT PRIMARY KEY AUTO_INCREMENT,
    fecpre DATE NOT NULL,
    fecdpre DATE NULL,
    devpre BIT NOT NULL DEFAULT 0,
    estpre BIT NOT NULL DEFAULT 1,
    codalu INT NOT NULL,
    codeje INT NOT NULL,
    codestl INT NOT NULL,
    FOREIGN KEY (codeje) REFERENCES ejemplarlibro(codeje)
) ENGINE=InnoDB;

INSERT INTO libro(isbnlib, titlib, autlib, deslib, estlib, codcatl, codedi) VALUES
('9780134685991','Effective Java','Joshua Bloch','Buenas prácticas para programación Java',1,1,1),
('9780132350884','Clean Code','Robert C. Martin','Principios para escribir código limpio',1,4,1),
('9786071503145','Fundamentos de Bases de Datos','Silberschatz, Korth y Sudarshan','Conceptos fundamentales de bases de datos',1,2,2),
('9788426728210','SQL','Varios autores','Fundamentos y consultas SQL',1,2,3),
('9780133594140','Computer Networks','Andrew S. Tanenbaum','Fundamentos de redes de computadoras',1,3,1),
('9786071513830','Administración','Stephen Robbins','Fundamentos de administración',1,5,2),
('9788499647351','Ingeniería del Software','Ian Sommerville','Procesos y desarrollo de software',1,4,4),
('9786075224565','Tecnología Educativa','Varios autores','Uso de tecnología aplicada a la educación',1,6,6);

INSERT INTO ejemplarlibro(codlib, codejemplar, estadoeje, esteje) VALUES
(1,'LIB-001-A','DISPONIBLE',1),
(1,'LIB-001-B','DISPONIBLE',1),
(2,'LIB-002-A','DISPONIBLE',1),
(2,'LIB-002-B','DISPONIBLE',1),
(3,'LIB-003-A','DISPONIBLE',1),
(3,'LIB-003-B','DISPONIBLE',1),
(4,'LIB-004-A','DISPONIBLE',1),
(4,'LIB-004-B','DISPONIBLE',1),
(5,'LIB-005-A','DISPONIBLE',1),
(5,'LIB-005-B','DISPONIBLE',1),
(6,'LIB-006-A','DISPONIBLE',1),
(6,'LIB-006-B','DISPONIBLE',1),
(7,'LIB-007-A','DISPONIBLE',1),
(7,'LIB-007-B','DISPONIBLE',1),
(8,'LIB-008-A','DISPONIBLE',1),
(8,'LIB-008-B','DISPONIBLE',1);

INSERT INTO prestamolibro(fecpre, fecdpre, devpre, estpre, codalu, codeje, codestl) VALUES
('2026-04-01','2026-04-08',1,1,1,1,2),
('2026-04-03','2026-04-10',1,1,2,3,2),
('2026-05-01',NULL,0,1,3,5,1),
('2026-05-02',NULL,0,1,4,7,1),
('2026-05-03','2026-05-12',1,1,5,9,2),
('2026-05-05',NULL,0,1,6,11,3);
