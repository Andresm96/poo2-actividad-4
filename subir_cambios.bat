@echo off
chcp 65001 >nul
cd /d "%~dp0"
title Subir cambios a GitHub

set "USUARIO=Andresm96"
set "REPO=poo2-aa4-cafeteria-descuentos"
set "URL_REPO=https://github.com/%USUARIO%/%REPO%.git"

if not exist ".git" (
  echo Primero ejecute subir_repositorio.bat
  pause
  exit /b 1
)

echo [1/2] Guardando el cambio a pesos colombianos en un commit...
git add -A
git diff --cached --quiet
if errorlevel 1 (
  git commit -q -m "Precios en pesos colombianos: descuento desde $10.000 y redondeo a pesos"
) else (
  echo No hay cambios nuevos para guardar.
)
git log --oneline

echo.
echo [2/2] Subiendo a GitHub...
git remote get-url origin >nul 2>nul
if errorlevel 1 goto crear_remoto
goto subir

:crear_remoto
echo.
echo Todavía no está conectado con GitHub. Hágalo así:
echo   1. Se va a abrir https://github.com/new
echo   2. En "Repository name" escriba: %REPO%
echo   3. Déjelo en Public, NO marque "Add a README" y presione "Create repository".
echo   Si ya lo había creado antes, no lo cree otra vez: solo cierre esa página.
start "" https://github.com/new
echo.
echo Cuando esté listo, presione una tecla para subir el código...
pause >nul
git remote add origin %URL_REPO%

:subir
git push -u origin main
if errorlevel 1 (
  echo.
  echo El push falló. Revise que el repositorio exista en GitHub y que haya iniciado sesión.
  pause
  exit /b 1
)

echo.
echo Listo. Abriendo la lista de commits en GitHub...
start "" https://github.com/%USUARIO%/%REPO%/commits/main
pause
