# Sistema Universitario UNFPG - Microservicios

Arquitectura de microservicios desarrollada con **Java 21**, **Spring Boot 3.2.5**, **Spring Cloud 2023.0.2** (Gateway y OpenFeign) y **Maven**.

## Arquitectura y Puertos

| Microservicio | Puerto | Motor / Base de datos | Descripción |
| :--- | :---: | :--- | :--- |
| `unfpg-gateway` | `8190` | — | API Gateway (punto de entrada único `/api/**`) |
| `unfpg-catalogo` | `8192` | PostgreSQL (`bd_unfpg_catalogo`) | Tablas maestras y catálogos |
| `unfpg-persona` | `8088` | MySQL (`bd_unfpg_persona`) | Alumnos, docentes y empleados |
| `unfpg-seguridad` | `8089` | PostgreSQL (`bd_unfpg_seguridad`) | Roles y usuarios |
| `unfpg-academico` | `8181` | MySQL (`bd_unfpg_academico`) | Facultades, cursos, matrículas, notas y asistencia |
| `unfpg-financiero` | `8182` | PostgreSQL (`bd_unfpg_financiero`) | Órdenes de pago, pagos y consulta de deuda |
| `unfpg-biblioteca` | `8183` | MySQL (`bd_unfpg_biblioteca`) | Libros, ejemplares y préstamos |
| `unfpg-aulavirtual` | `8187` | PostgreSQL (`bd_unfpg_aulavirtual`) | Cursos, evaluaciones y matrículas LMS |

## Orden sugerido de ejecución

1. `unfpg-catalogo` y `unfpg-persona` (dependencias base para validaciones cruzadas)
2. `unfpg-seguridad` y `unfpg-academico`
3. `unfpg-financiero`, `unfpg-biblioteca` y `unfpg-aulavirtual`
4. `unfpg-gateway`

## Ejecución local

Dentro de la carpeta de cada microservicio:

```bash
mvn spring-boot:run