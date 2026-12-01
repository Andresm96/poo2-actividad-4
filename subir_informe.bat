@echo off
chcp 65001 >nul
cd /d "%~dp0"
title Subir informe AA4 a GitHub

if not exist ".git" (
  echo Primero ejecute subir_repositorio.bat
  pause
  exit /b 1
)

git add informe
git commit -m "Informe final de la AA4 (PDF y Word)"
git push
start "" https://github.com/Andresm96/poo2-aa4-cafeteria-descuentos
pause
