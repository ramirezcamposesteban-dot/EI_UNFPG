# Sistema Integral Universitario UNFPG (`EI_UNFPG`)

Arquitectura de microservicios para la gestión académica y administrativa del sistema universitario **UNFPG**, construida con **Java 21**, **Spring Boot 3.2.5** y **Spring Cloud 2023.0.2** (Gateway y OpenFeign). La solución separa **51 tablas** en **7 bases de datos independientes** (MySQL y PostgreSQL), expuestas a través de un único punto de entrada (**API Gateway**).

## Arquitectura y Servicios

Cada microservicio conserva la propiedad exclusiva de sus datos y accede a ellos mediante `JdbcTemplate`. Las consultas integradas consumen servicios propietarios usando **OpenFeign**, y las referencias externas en altas/actualizaciones se validan por HTTP.

| Servicio | Puerto HTTP | Motor de BD | Base de Datos | Tablas |
| :--- | :---: | :---: | :--- | :---: |
| **API Gateway** | `8190` | — | Sin base de datos | — |
| **Académico** | `8181` | MySQL (`:3307`) | `bd_unfpg_academico` | 13 |
| **Financiero** | `8182` | PostgreSQL (`:5432`) | `bd_unfpg_financiero` | 2 |
| **Biblioteca** | `8183` | MySQL (`:3307`) | `bd_unfpg_biblioteca` | 3 |
| **Aula Virtual** | `8187` | PostgreSQL (`:5432`) | `bd_unfpg_aulavirtual` | 3 |
| **Persona** | `8088` | MySQL (`:3307`) | `bd_unfpg_persona` | 5 |
| **Seguridad** | `8089` | PostgreSQL (`:5432`) | `bd_unfpg_seguridad` | 3 |
| **Catálogo** | `8192` | PostgreSQL (`:5432`) | `bd_unfpg_catalogo` | 22 |

> **Total:** 51 tablas distribuidas en 7 bases de datos independientes.

## Estructura del Repositorio

```text
EI_UNFPG/
├── 01_Base_de_Datos/                 # Scripts SQL para MySQL (:3307) y PostgreSQL (:5432)
├── 03_Diagramas/                     # Diagramas de arquitectura, vistas y modelos de datos
├── 04_Postman/                       # Colección EI_UNFPG.postman_collection.json
├── unfpg_microservicios/             # Proyectos Maven independientes (7 servicios + Gateway)
└── UNFPG_Documento_Arquitectura.docx # Documento técnico de arquitectura (versión 2.0)
