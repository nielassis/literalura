@echo off
set DB_HOST=localhost:5432
set DB_NAME=literalura
set DB_USER=admin
set DB_PASSWORD=admin

call mvnw.cmd spring-boot:run 