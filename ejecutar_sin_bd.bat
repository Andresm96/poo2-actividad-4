@echo off
rem Prueba del error de conexión: le paso una carpeta que no existe,
rem así SQLite no puede crear el archivo y salta la SQLException.
call "%~dp0ejecutar.bat" "jdbc:sqlite:C:/carpeta/inexistente/cafeteria.db"
