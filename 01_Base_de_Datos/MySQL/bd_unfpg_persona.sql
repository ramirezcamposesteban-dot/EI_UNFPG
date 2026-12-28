CREATE DATABASE IF NOT EXISTS bd_unfpg_persona CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE bd_unfpg_persona;

CREATE TABLE alumno(
codalu INT PRIMARY KEY AUTO_INCREMENT,
    nomalu VARCHAR(50) NOT NULL,
    apepalu VARCHAR(40) NOT NULL,
    apemalu VARCHAR(40) NOT NULL,
    fecnac DATE NOT NULL,
    numdoc VARCHAR(20) NOT NULL UNIQUE,
    nacalu VARCHAR(20) NOT NULL,
    diralu TEXT NOT NULL,
    telalu VARCHAR(15) NULL,
    celalu VARCHAR(15) NULL,
    coralu VARCHAR(100) NOT NULL UNIQUE,
    estalu BIT NOT NULL DEFAULT 1,
    crealu TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    coddis INT NOT NULL,
    codsex INT NOT NULL,
    codtipd INT NOT NULL,
    codestc INT NOT NULL
) ENGINE=InnoDB;

CREATE TABLE docente(
coddoc INT PRIMARY KEY AUTO_INCREMENT,
    nomdoc VARCHAR(50) NOT NULL,
    apepdoc VARCHAR(40) NOT NULL,
    apemdoc VARCHAR(40) NOT NULL,
    fecnac DATE NOT NULL,
    numdoc VARCHAR(20) NOT NULL UNIQUE,
    nacdoc VARCHAR(20) NOT NULL,
    dirdoc TEXT NOT NULL,
    teldoc VARCHAR(15) NULL,
    celdoc VARCHAR(15) NOT NULL,
    cordoc VARCHAR(100) NOT NULL UNIQUE,
    estdoc BIT NOT NULL DEFAULT 1,
    credoc TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    suedoc DECIMAL(8,2) NOT NULL,
    coddis INT NOT NULL,
    codsex INT NOT NULL,
    codtipd INT NOT NULL,
    codestc INT NOT NULL,
    CHECK (suedoc >= 0)
) ENGINE=InnoDB;

CREATE TABLE docentegrado(
coddoc INT NOT NULL,
    codgrai INT NOT NULL,
    institucion VARCHAR(150) NOT NULL,
    anioobtencion DATE NOT NULL,
    nomesp VARCHAR(100) NOT NULL,
    PRIMARY KEY(coddoc,codgrai),
    FOREIGN KEY (coddoc) REFERENCES docente(coddoc)
) ENGINE=InnoDB;

CREATE TABLE empleado(
codemp INT PRIMARY KEY AUTO_INCREMENT,
    nomemp VARCHAR(50) NOT NULL,
    apepemp VARCHAR(40) NOT NULL,
    apememp VARCHAR(40) NOT NULL,
    fecnac DATE NOT NULL,
    numdoc VARCHAR(20) NOT NULL UNIQUE,
    nacemp VARCHAR(20) NOT NULL,
    diremp TEXT NOT NULL,
    telemp VARCHAR(15) NULL,
    celemp VARCHAR(15) NOT NULL,
    coremp VARCHAR(100) NOT NULL UNIQUE,
    estemp BIT NOT NULL DEFAULT 1,
    creemp TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    sueemp DECIMAL(8,2) NOT NULL,
    codare INT NOT NULL,
    codcar INT NOT NULL,
    coddis INT NOT NULL,
    codsex INT NOT NULL,
    codtipd INT NOT NULL,
    codestc INT NOT NULL,
    CHECK (sueemp >= 0)
) ENGINE=InnoDB;

CREATE TABLE empleadogrado(
codemp INT NOT NULL,
    codgrai INT NOT NULL,
    institucion VARCHAR(150) NOT NULL,
    anioobtencion DATE NOT NULL,
    nomesp VARCHAR(100) NOT NULL,
    PRIMARY KEY(codemp,codgrai),
    FOREIGN KEY (codemp) REFERENCES empleado(codemp)
) ENGINE=InnoDB;

INSERT INTO alumno(nomalu, apepalu, apemalu, fecnac, numdoc, nacalu, diralu, telalu, celalu, coralu, estalu, coddis, codsex, codtipd, codestc) VALUES
('Juan Carlos','Ramirez','Lopez','2005-03-15','78000001','Peruana','Av. Los Próceres 123 - San Juan de Lurigancho','014500001','900100001','juan.ramirez@unfpg.edu.pe',1,32,1,1,1),
('Maria Fernanda','Torres','Diaz','2004-07-22','78000002','Peruana','Jr. Las Gardenias 456 - Jesús María','014500002','900100002','maria.torres@unfpg.edu.pe',1,12,2,1,1),
('Luis Alberto','Mendoza','Rios','2003-11-10','78000003','Peruana','Av. Universitaria 789 - Los Olivos','014500003','900100003','luis.mendoza@unfpg.edu.pe',1,17,1,1,1),
('Andrea Valeria','Flores','Soto','2005-01-30','78000004','Peruana','Calle Los Cedros 321 - Ate','014500004','900100004','andrea.flores@unfpg.edu.pe',1,2,2,1,1),
('Pedro Miguel','Castillo','Perez','2004-09-18','78000005','Peruana','Av. Central 555 - Comas','014500005','900100005','pedro.castillo@unfpg.edu.pe',1,9,1,1,1),
('Lucia Daniela','Garcia','Vargas','2006-04-05','78000006','Peruana','Jr. San Martín 222 - Lima','014500006','900100006','lucia.garcia@unfpg.edu.pe',1,15,2,1,1),
('Carlos Eduardo','Sanchez','Morales','2003-12-12','78000007','Peruana','Av. Primavera 888 - Santiago de Surco','014500007','900100007','carlos.sanchez@unfpg.edu.pe',1,40,1,1,1),
('Sofia Camila','Rojas','Fernandez','2005-06-27','78000008','Peruana','Calle Los Pinos 444 - San Miguel','014500008','900100008','sofia.rojas@unfpg.edu.pe',1,36,2,1,1),
('Diego Armando','Vega','Castro','2004-02-14','78000009','Peruana','Av. Grau 999 - La Victoria','014500009','900100009','diego.vega@unfpg.edu.pe',1,14,1,1,1),
('Valentina','Herrera','Campos','2006-08-09','78000010','Peruana','Jr. Los Rosales 101 - Miraflores','014500010','900100010','valentina.herrera@unfpg.edu.pe',1,21,2,1,1);

INSERT INTO docente(nomdoc, apepdoc, apemdoc, fecnac, numdoc, nacdoc, dirdoc, teldoc, celdoc, cordoc, estdoc, suedoc, coddis, codsex, codtipd, codestc) VALUES
('Mario Antonio','Huapalla','Morales','1980-02-10','70000001','Peruana','Av. Universitaria 100','014600001','910200001','mario.huapalla@unfpg.edu.pe',1,4500,15,1,1,2),
('Patricia Elena','Salazar','Ramos','1982-06-18','70000002','Peruana','Av. Arequipa 1200','014600002','910200002','patricia.salazar@unfpg.edu.pe',1,4200,12,2,1,2),
('Jorge Luis','Mendoza','Castro','1978-09-05','70000003','Peruana','Jr. Lima 320','014600003','910200003','jorge.mendoza@unfpg.edu.pe',1,4800,17,1,1,2),
('Claudia Rosa','Fernandez','Vega','1985-01-22','70000004','Peruana','Av. Benavides 450','014600004','910200004','claudia.fernandez@unfpg.edu.pe',1,4100,21,2,1,1),
('Ricardo José','Torres','Flores','1981-11-30','70000005','Peruana','Av. Brasil 800','014600005','910200005','ricardo.torres@unfpg.edu.pe',1,4400,24,1,1,2),
('Ana María','Rojas','Soto','1986-04-14','70000006','Peruana','Calle Central 200','014600006','910200006','ana.rojas@unfpg.edu.pe',1,4000,30,2,1,1);

INSERT INTO docentegrado(coddoc, codgrai, institucion, anioobtencion, nomesp) VALUES
(1,3,'Universidad Nacional Mayor de San Marcos','2015-12-15','Gestión Educativa'),
(1,2,'Universidad Tecnológica del Perú','2008-12-20','Ingeniería de Sistemas'),
(2,3,'Universidad Nacional Federico Villarreal','2016-12-10','Educación Superior'),
(3,4,'Universidad Nacional de Ingeniería','2018-11-20','Ingeniería de Software'),
(4,3,'Universidad de Lima','2017-12-18','Administración'),
(5,3,'Universidad Nacional Mayor de San Marcos','2014-12-12','Redes y Comunicaciones'),
(6,3,'Pontificia Universidad Católica del Perú','2019-12-10','Educación');

INSERT INTO empleado(nomemp, apepemp, apememp, fecnac, numdoc, nacemp, diremp, telemp, celemp, coremp, estemp, sueemp, codare, codcar, coddis, codsex, codtipd, codestc) VALUES
('Roberto','Orue','Bustamante','1975-05-10','72000001','Peruana','Av. Arequipa 1201','014700001','920300001','roberto.orue@unfpg.edu.pe',1,5000,1,1,15,1,1,2),
('Julia','Mendoza','Ramos','1988-08-21','72000002','Peruana','Jr. Central 220','014700002','920300002','julia.mendoza@unfpg.edu.pe',1,2800,2,2,12,2,1,1),
('Carlos','Vargas','León','1984-03-11','72000003','Peruana','Av. Colonial 410','014700003','920300003','carlos.vargas@unfpg.edu.pe',1,3200,3,3,44,1,1,2),
('Rosa','Paredes','Díaz','1990-07-17','72000004','Peruana','Av. La Marina 350','014700004','920300004','rosa.paredes@unfpg.edu.pe',1,2600,4,4,36,2,1,1),
('Miguel','Castro','Reyes','1987-12-02','72000005','Peruana','Av. Universitaria 500','014700005','920300005','miguel.castro@unfpg.edu.pe',1,3800,5,5,17,1,1,2),
('Elena','Flores','Campos','1992-09-14','72000006','Peruana','Jr. Los Olivos 150','014700006','920300006','elena.flores@unfpg.edu.pe',1,2400,1,6,9,2,1,1);

INSERT INTO empleadogrado(codemp, codgrai, institucion, anioobtencion, nomesp) VALUES
(1,3,'Universidad Nacional Federico Villarreal','2012-12-15','Gestión Pública'),
(2,2,'Universidad César Vallejo','2014-12-10','Administración'),
(3,2,'Universidad Nacional del Callao','2010-12-12','Contabilidad'),
(4,1,'Universidad Nacional Mayor de San Marcos','2015-12-18','Bibliotecología'),
(5,2,'Universidad Tecnológica del Perú','2013-12-20','Ingeniería de Sistemas'),
(6,1,'Instituto Superior Tecnológico','2016-12-15','Administración');
