CREATE DATABASE IF NOT EXISTS bd_unfpg_academico CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE bd_unfpg_academico;

CREATE TABLE facultad(
codfac INT PRIMARY KEY AUTO_INCREMENT,
    nomfac VARCHAR(50) NOT NULL UNIQUE,
    desfac TEXT NOT NULL,
    estfac BIT NOT NULL DEFAULT 1
) ENGINE=InnoDB;

CREATE TABLE aula(
codaul INT PRIMARY KEY AUTO_INCREMENT,
    nomaul VARCHAR(50) NOT NULL UNIQUE,
    capaul INT NOT NULL,
    codubi INT NOT NULL,
    codtipa INT NOT NULL,
    codesta INT NOT NULL,
    CHECK (capaul > 0)
) ENGINE=InnoDB;

CREATE TABLE periodoacademico(
codper INT PRIMARY KEY AUTO_INCREMENT,
    nomper VARCHAR(20) NOT NULL UNIQUE,
    fecini DATE NULL,
    fecfin DATE NULL,
    desper TEXT NULL,
    estper BIT NOT NULL DEFAULT 1,
    CHECK (fecfin IS NULL OR fecini IS NULL OR fecfin >= fecini)
) ENGINE=InnoDB;

CREATE TABLE programa(
codprog INT PRIMARY KEY AUTO_INCREMENT,
    nomprog VARCHAR(100) NOT NULL,
    estprog BIT NOT NULL DEFAULT 1,
    codfac INT NOT NULL,
    FOREIGN KEY(codfac) REFERENCES facultad(codfac)
) ENGINE=InnoDB;

CREATE TABLE planestudio(
codpla INT PRIMARY KEY AUTO_INCREMENT,
    nompla VARCHAR(100) NOT NULL,
    despla TEXT NULL,
    estpla BIT NOT NULL DEFAULT 1,
    codprog INT NOT NULL,
    FOREIGN KEY(codprog) REFERENCES programa(codprog)
) ENGINE=InnoDB;

CREATE TABLE curso(
codcur INT PRIMARY KEY AUTO_INCREMENT,
    sercur VARCHAR(20) NOT NULL UNIQUE,
    nomcur VARCHAR(150) NOT NULL,
    crecur INT NOT NULL DEFAULT 0,
    blocur INT NOT NULL DEFAULT 0,
    codprog INT NOT NULL,
    CHECK (crecur >= 0),
    CHECK (blocur >= 0),
    FOREIGN KEY (codprog) REFERENCES programa(codprog)
) ENGINE=InnoDB;

CREATE TABLE seccion(
codsec INT PRIMARY KEY AUTO_INCREMENT,
    capsec INT NOT NULL DEFAULT 30,
    codcur INT NOT NULL,
    coddoc INT NOT NULL,
    codper INT NOT NULL,
    CHECK (capsec > 0),
    FOREIGN KEY (codcur) REFERENCES curso(codcur),
    FOREIGN KEY (codper) REFERENCES periodoacademico(codper)
) ENGINE=InnoDB;

CREATE TABLE horario(
codhor INT PRIMARY KEY AUTO_INCREMENT,
    codblo INT NOT NULL,
    codsec INT NOT NULL,
    coddias INT NOT NULL,
    codaul INT NOT NULL,
    FOREIGN KEY (codsec) REFERENCES seccion(codsec),
    FOREIGN KEY (codaul) REFERENCES aula(codaul),
    UNIQUE(codblo, coddias, codaul)
) ENGINE=InnoDB;

CREATE TABLE matricula(
nummat INT PRIMARY KEY AUTO_INCREMENT,
    obsmat TEXT NULL,
    fecmat TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    codalu INT NOT NULL,
    codestm INT NOT NULL,
    codtipm INT NOT NULL,
    codper INT NOT NULL,
    estmat BIT NOT NULL DEFAULT 1,
    FOREIGN KEY (codper) REFERENCES periodoacademico(codper),
    UNIQUE(codalu, codper)
) ENGINE=InnoDB;

CREATE TABLE detallematricula(
coddet INT PRIMARY KEY AUTO_INCREMENT,
    estdet BIT NOT NULL DEFAULT 1,
    nummat INT NOT NULL,
    codsec INT NOT NULL,
    FOREIGN KEY (nummat) REFERENCES matricula(nummat),
    FOREIGN KEY (codsec) REFERENCES seccion(codsec),
    UNIQUE(nummat, codsec)
) ENGINE=InnoDB;

CREATE TABLE calificacion(
codcal INT PRIMARY KEY AUTO_INCREMENT,
    feccal DATETIME NOT NULL,
    nota DECIMAL(5,2) NOT NULL,
    coddet INT NOT NULL,
    codsec INT NOT NULL,
    codtipc INT NOT NULL,
    CHECK (nota >= 0 AND nota <= 20),
    FOREIGN KEY (coddet) REFERENCES detallematricula(coddet),
    FOREIGN KEY (codsec) REFERENCES seccion(codsec)
) ENGINE=InnoDB;

CREATE TABLE asistencia(
codasis INT PRIMARY KEY AUTO_INCREMENT,
    fecasis DATETIME NOT NULL,
    presente BIT NOT NULL DEFAULT 0,
    justificada BIT NOT NULL DEFAULT 0,
    coddet INT NOT NULL,
    codsec INT NOT NULL,
    FOREIGN KEY (coddet) REFERENCES detallematricula(coddet),
    FOREIGN KEY (codsec) REFERENCES seccion(codsec)
) ENGINE=InnoDB;

CREATE TABLE traslado(
codtra INT PRIMARY KEY AUTO_INCREMENT,
    progori VARCHAR(100) NULL,
    uniori VARCHAR(100) NULL,
    esttras BIT NOT NULL DEFAULT 1,
    nummat INT NOT NULL,
    FOREIGN KEY (nummat) REFERENCES matricula(nummat)
) ENGINE=InnoDB;

INSERT INTO facultad(nomfac, desfac, estfac) VALUES
('Ingeniería y Tecnología','Facultad orientada a ingeniería, computación y tecnologías de información',1),
('Ciencias Empresariales','Facultad orientada a administración, contabilidad y gestión',1),
('Humanidades y Educación','Facultad orientada a educación y ciencias humanas',1);

INSERT INTO periodoacademico(nomper, fecini, fecfin, desper, estper) VALUES
('2026-I','2026-03-16','2026-07-18','Primer período académico 2026',1),
('2026-II','2026-08-17','2026-12-19','Segundo período académico 2026',1);

INSERT INTO aula(nomaul, capaul, codubi, codtipa, codesta) VALUES
('A-101',35,1,1,1),
('A-102',35,1,1,1),
('A-201',40,2,1,1),
('LAB-01',30,3,2,1),
('LAB-02',30,3,2,1),
('LAB-03',25,3,3,1),
('AUD-01',100,4,4,1),
('A-202',40,2,1,1);

INSERT INTO programa(nomprog, estprog, codfac) VALUES
('Ingeniería de Sistemas',1,1),
('Ingeniería de Software',1,1),
('Administración de Empresas',1,2),
('Educación',1,3);

INSERT INTO planestudio(nompla, despla, estpla, codprog) VALUES
('Plan 2026 - Ingeniería de Sistemas','Plan curricular vigente desde 2026',1,1),
('Plan 2026 - Ingeniería de Software','Plan curricular vigente desde 2026',1,2),
('Plan 2026 - Administración','Plan curricular vigente desde 2026',1,3),
('Plan 2026 - Educación','Plan curricular vigente desde 2026',1,4);

INSERT INTO curso(sercur, nomcur, crecur, blocur, codprog) VALUES
('IS101','Fundamentos de Programación',4,4,1),
('IS102','Base de Datos I',4,4,1),
('IS103','Arquitectura de Computadoras',3,3,1),
('IS104','Redes de Computadoras',4,4,1),
('SW101','Ingeniería de Software I',4,4,2),
('SW102','Desarrollo Web',4,4,2),
('AD101','Fundamentos de Administración',3,3,3),
('AD102','Contabilidad General',4,4,3),
('ED101','Fundamentos de Educación',3,3,4),
('ED102','Tecnología Educativa',4,4,4);

INSERT INTO seccion(capsec, codcur, coddoc, codper) VALUES
(30,1,1,1),
(30,2,3,1),
(30,3,5,1),
(30,4,5,1),
(30,5,3,1),
(30,6,1,1),
(35,7,4,1),
(35,8,4,1),
(30,9,6,1),
(30,10,6,1);

INSERT INTO horario(codblo, codsec, coddias, codaul) VALUES
(1,1,1,4),
(2,1,3,4),
(1,2,2,5),
(2,2,4,5),
(3,3,1,1),
(3,4,2,2),
(4,5,3,1),
(4,6,4,4),
(5,7,1,3),
(5,8,2,3),
(6,9,3,8),
(6,10,4,8);

INSERT INTO matricula(obsmat, codalu, codestm, codtipm, codper, estmat) VALUES
('Matrícula regular 2026-I',1,2,1,1,1),
('Matrícula regular 2026-I',2,2,1,1,1),
('Matrícula regular 2026-I',3,2,1,1,1),
('Matrícula regular 2026-I',4,2,1,1,1),
('Matrícula regular 2026-I',5,2,1,1,1),
('Matrícula regular 2026-I',6,2,1,1,1),
('Matrícula regular 2026-I',7,2,1,1,1),
('Matrícula regular 2026-I',8,2,1,1,1),
('Matrícula regular 2026-I',9,2,1,1,1),
('Matrícula regular 2026-I',10,2,1,1,1);

INSERT INTO detallematricula(estdet, nummat, codsec) VALUES
(1,1,1),
(1,1,2),
(1,2,2),
(1,2,3),
(1,3,3),
(1,3,4),
(1,4,4),
(1,4,5),
(1,5,5),
(1,5,6),
(1,6,6),
(1,6,7),
(1,7,7),
(1,7,8),
(1,8,8),
(1,8,9),
(1,9,9),
(1,9,10),
(1,10,10),
(1,10,1);

INSERT INTO calificacion(feccal, nota, coddet, codsec, codtipc) VALUES
('2026-05-11 10:00:00',13,1,1,1),
('2026-06-11 10:00:00',14,1,1,2),
('2026-05-12 10:00:00',14,2,2,1),
('2026-06-12 10:00:00',15,2,2,2),
('2026-05-13 10:00:00',15,3,2,1),
('2026-06-13 10:00:00',16,3,2,2),
('2026-05-14 10:00:00',16,4,3,1),
('2026-06-14 10:00:00',17,4,3,2),
('2026-05-15 10:00:00',17,5,3,1),
('2026-06-15 10:00:00',18,5,3,2),
('2026-05-16 10:00:00',18,6,4,1),
('2026-06-16 10:00:00',19,6,4,2),
('2026-05-17 10:00:00',19,7,4,1),
('2026-06-17 10:00:00',20,7,4,2),
('2026-05-18 10:00:00',12,8,5,1),
('2026-06-18 10:00:00',13,8,5,2),
('2026-05-19 10:00:00',13,9,5,1),
('2026-06-19 10:00:00',14,9,5,2),
('2026-05-10 10:00:00',14,10,6,1),
('2026-06-10 10:00:00',15,10,6,2),
('2026-05-11 10:00:00',15,11,6,1),
('2026-06-11 10:00:00',16,11,6,2),
('2026-05-12 10:00:00',16,12,7,1),
('2026-06-12 10:00:00',17,12,7,2),
('2026-05-13 10:00:00',17,13,7,1),
('2026-06-13 10:00:00',18,13,7,2),
('2026-05-14 10:00:00',18,14,8,1),
('2026-06-14 10:00:00',19,14,8,2),
('2026-05-15 10:00:00',19,15,8,1),
('2026-06-15 10:00:00',20,15,8,2),
('2026-05-16 10:00:00',12,16,9,1),
('2026-06-16 10:00:00',13,16,9,2),
('2026-05-17 10:00:00',13,17,9,1),
('2026-06-17 10:00:00',14,17,9,2),
('2026-05-18 10:00:00',14,18,10,1),
('2026-06-18 10:00:00',15,18,10,2),
('2026-05-19 10:00:00',15,19,10,1),
('2026-06-19 10:00:00',16,19,10,2),
('2026-05-10 10:00:00',16,20,1,1),
('2026-06-10 10:00:00',17,20,1,2);

INSERT INTO asistencia(fecasis, presente, justificada, coddet, codsec) VALUES
('2026-04-06 08:00:00',1,0,1,1),
('2026-04-13 08:00:00',1,0,1,1),
('2026-04-20 08:00:00',1,0,1,1),
('2026-04-06 08:00:00',1,0,2,2),
('2026-04-13 08:00:00',1,0,2,2),
('2026-04-20 08:00:00',1,0,2,2),
('2026-04-06 08:00:00',1,0,3,2),
('2026-04-13 08:00:00',1,0,3,2),
('2026-04-20 08:00:00',1,0,3,2),
('2026-04-06 08:00:00',1,0,4,3),
('2026-04-13 08:00:00',1,0,4,3),
('2026-04-20 08:00:00',1,0,4,3),
('2026-04-06 08:00:00',1,0,5,3),
('2026-04-13 08:00:00',1,0,5,3),
('2026-04-20 08:00:00',1,0,5,3),
('2026-04-06 08:00:00',1,0,6,4),
('2026-04-13 08:00:00',1,0,6,4),
('2026-04-20 08:00:00',1,0,6,4),
('2026-04-06 08:00:00',1,0,7,4),
('2026-04-13 08:00:00',1,0,7,4),
('2026-04-20 08:00:00',0,0,7,4),
('2026-04-06 08:00:00',1,0,8,5),
('2026-04-13 08:00:00',0,1,8,5),
('2026-04-20 08:00:00',1,0,8,5),
('2026-04-06 08:00:00',0,0,9,5),
('2026-04-13 08:00:00',1,0,9,5),
('2026-04-20 08:00:00',1,0,9,5),
('2026-04-06 08:00:00',1,0,10,6),
('2026-04-13 08:00:00',1,0,10,6),
('2026-04-20 08:00:00',1,0,10,6),
('2026-04-06 08:00:00',1,0,11,6),
('2026-04-13 08:00:00',1,0,11,6),
('2026-04-20 08:00:00',1,0,11,6),
('2026-04-06 08:00:00',1,0,12,7),
('2026-04-13 08:00:00',1,0,12,7),
('2026-04-20 08:00:00',1,0,12,7),
('2026-04-06 08:00:00',1,0,13,7),
('2026-04-13 08:00:00',1,0,13,7),
('2026-04-20 08:00:00',1,0,13,7),
('2026-04-06 08:00:00',1,0,14,8),
('2026-04-13 08:00:00',1,0,14,8),
('2026-04-20 08:00:00',1,0,14,8),
('2026-04-06 08:00:00',1,0,15,8),
('2026-04-13 08:00:00',1,0,15,8),
('2026-04-20 08:00:00',1,0,15,8),
('2026-04-06 08:00:00',1,0,16,9),
('2026-04-13 08:00:00',1,0,16,9),
('2026-04-20 08:00:00',0,1,16,9),
('2026-04-06 08:00:00',1,0,17,9),
('2026-04-13 08:00:00',0,0,17,9),
('2026-04-20 08:00:00',1,0,17,9),
('2026-04-06 08:00:00',0,1,18,10),
('2026-04-13 08:00:00',1,0,18,10),
('2026-04-20 08:00:00',1,0,18,10),
('2026-04-06 08:00:00',1,0,19,10),
('2026-04-13 08:00:00',1,0,19,10),
('2026-04-20 08:00:00',1,0,19,10),
('2026-04-06 08:00:00',1,0,20,1),
('2026-04-13 08:00:00',1,0,20,1),
('2026-04-20 08:00:00',1,0,20,1);

INSERT INTO traslado(progori, uniori, esttras, nummat) VALUES
('Ingeniería Informática','Universidad de origen A',1,3),
('Administración','Universidad de origen B',1,8);
