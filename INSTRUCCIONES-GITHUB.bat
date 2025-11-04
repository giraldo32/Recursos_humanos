@echo off
echo ========================================
echo Preparando proyecto para GitHub
echo ========================================
echo.

echo INSTRUCCIONES:
echo.
echo 1. Primero, crea el repositorio en GitHub:
echo    - Ve a: https://github.com/new
echo    - Nombre: Recursos_humanos
echo    - NO inicialices con README
echo    - Haz clic en "Create repository"
echo.
echo 2. Luego ejecuta estos comandos UNO POR UNO:
echo.
echo git init
echo git add .
echo git commit -m "Primer commit: Sistema de gestion de funcionarios"
echo git branch -M main
echo git remote add origin https://github.com/giraldo32/Recursos_humanos.git
echo git push -u origin main
echo.
echo 3. Cuando te pida credenciales:
echo    Usuario: giraldo32
echo    Password: Tu token de GitHub (NO tu password)
echo.
echo    Crea un token en: https://github.com/settings/tokens
echo.
echo ========================================
echo.
pause
