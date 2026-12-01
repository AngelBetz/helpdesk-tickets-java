# Help Desk Tickets - Java + SQL

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=flat&logo=java&logoColor=white) ![SQL](https://img.shields.io/badge/SQL-MySQL%2FPostgreSQL-4479A1?style=flat&logo=mysql&logoColor=white) ![License](https://img.shields.io/badge/License-MIT-green?style=flat)


Sistema simple de tickets de soporte tecnico (Help Desk) en Java con base de datos SQL. Permite crear, listar, asignar y cerrar tickets, con prioridades y categorias.

## Funcionalidades
- Crear ticket: titulo, descripcion, prioridad (BAJA/MEDIA/ALTA/CRITICA), categoria (REDES, HARDWARE, SOFTWARE, CUENTAS)
- Listar tickets abiertos
- Asignar ticket a tecnico
- Cerrar ticket con solucion
- Reporte de tickets por estado

## Base de datos
MySQL / PostgreSQL / SQLite compatible. Script en sql/schema.sql

## Compilar y ejecutar
javac -d out src/*.java
java -cp out HelpDeskApp

## Estructura
src/
  HelpDeskApp.java - Menu principal CLI
  Ticket.java - Modelo de ticket
  TicketDAO.java - Acceso a datos (en memoria para demo, facil migrar a JDBC)
sql/
  schema.sql - Esquema de base de datos

## Ejemplo
1. Crear ticket
2. Listar tickets
3. Asignar ticket
4. Cerrar ticket
5. Reporte
0. Salir

## Autor
Luis Angel Benitez Guadarrama - Ingenieria en Gestion de TI, UVEG
Proyecto para practica de soporte tecnico TI y SQL.

## Licencia
MIT