@echo off
chcp 65001 >nul
cd /d "%~dp0"
title Cafeteria - Descuentos (AA4)

where javac >nul 2>nul
if errorlevel 1 (
  echo No encuentro javac. Instale el JDK 17 o superior y vuelva a intentar.
  pause
  exit /b 1
)

echo Compilando el proyecto...
if exist out rmdir /s /q out
javac -encoding UTF-8 -d out -sourcepath src src\cafeteria\App.java
if errorlevel 1 (
  echo.
  echo Hubo un error al compilar.
  pause
  exit /b 1
)

echo Abriendo la aplicación...
java -cp "out;lib/*" cafeteria.App %*
