@echo off
chcp 65001 >nul
cd /d "%~dp0"
title Subir repositorio AA4 a GitHub

set "USUARIO=Andresm96"
set "REPO=poo2-aa4-cafeteria-descuentos"
set "URL_REPO=https://github.com/%USUARIO%/%REPO%.git"

where git >nul 2>nul
if errorlevel 1 (
  echo No encuentro Git. Instálelo desde https://git-scm.com y vuelva a intentar.
  pause
  exit /b 1
)

if exist ".git" (
  echo Esta carpeta ya es un repositorio Git. No hago nada para no repetir los commits.
  echo Si quiere empezar de cero, borre la carpeta oculta .git y vuelva a ejecutar.
  pause
  exit /b 1
)

echo.
echo [1/3] Creando el repositorio local y los commits...
git init -q
git symbolic-ref HEAD refs/heads/main
git config user.name >nul 2>nul || git config user.name "Andrés Felipe Murillo Cardona"
git config user.email >nul 2>nul || git config user.email "Andresm96@users.noreply.github.com"

git add .gitignore README.md src/cafeteria/modelo
git commit -q -m "Modelo de la cafetería: Producto, Bebida y Comida (herencia y polimorfismo)"

git add src/cafeteria/logica
git commit -q -m "Lógica de descuento: interfaz funcional ReglaDescuento y lambda del 15 %%"

git add lib src/cafeteria/persistencia
git commit -q -m "Conexión JDBC a SQLite con try-with-resources y manejo de SQLException"

git add src/cafeteria/vista src/cafeteria/App.java ejecutar.bat ejecutar_sin_bd.bat
git commit -q -m "Interfaz gráfica Swing: JFrame, JPanel, JTextField, JButton y JTextArea"

git add docs subir_repositorio.bat subir_informe.bat
git commit -q -m "Diagrama de clases UML y scripts para subir el proyecto"

git log --oneline

echo.
echo [2/3] Creando el repositorio en GitHub...
where gh >nul 2>nul
if not errorlevel 1 (
  gh repo create %REPO% --public --source . --remote origin --push && goto listo
)

echo.
echo Hágalo a mano (toma un minuto):
echo   1. Se va a abrir https://github.com/new
echo   2. En "Repository name" escriba: %REPO%
echo   3. Déjelo en Public, NO marque "Add a README" y presione "Create repository".
start "" https://github.com/new
echo.
echo Cuando ya lo haya creado, presione una tecla para subir el código...
pause >nul
git remote remove origin >nul 2>nul
git remote add origin %URL_REPO%
git push -u origin main
if errorlevel 1 (
  echo.
  echo El push falló. Revise que el repositorio exista y que haya iniciado sesión en GitHub.
  pause
  exit /b 1
)

:listo
echo.
echo [3/3] Listo. Abriendo la lista de commits en GitHub...
start "" https://github.com/%USUARIO%/%REPO%/commits/main
pause
