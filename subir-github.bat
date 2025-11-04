@echo off
chcp 65001 >nul
echo ========================================
echo   Subiendo proyecto a GitHub
echo ========================================
echo.

cd /d "%~dp0"

echo [1/8] Inicializando repositorio Git...
git init
if %errorlevel% neq 0 (
    echo ✗ Error al inicializar Git
    pause
    exit /b 1
)
echo ✓ Git inicializado

echo.
echo [2/8] Configurando usuario Git...
git config user.name "giraldo32"
git config user.email "giraldo32@users.noreply.github.com"
echo ✓ Usuario configurado

echo.
echo [3/8] Eliminando README antiguo (si existe)...
if exist README_NUEVO.md (
    del /f README.md 2>nul
    ren README_NUEVO.md README.md
    echo ✓ README actualizado
) else (
    echo ✓ README ya está actualizado
)

echo.
echo [4/8] Agregando archivos al repositorio...
git add .
if %errorlevel% neq 0 (
    echo ✗ Error al agregar archivos
    pause
    exit /b 1
)
echo ✓ Archivos agregados

echo.
echo [5/8] Creando commit inicial...
git commit -m "🎉 Primer commit: Sistema de gestión de funcionarios con PostgreSQL"
if %errorlevel% neq 0 (
    echo ✗ Error al crear commit
    pause
    exit /b 1
)
echo ✓ Commit creado

echo.
echo [6/8] Configurando rama principal...
git branch -M main
echo ✓ Rama main configurada

echo.
echo [7/8] Conectando con GitHub...
git remote remove origin 2>nul
git remote add origin https://github.com/giraldo32/Recursos_humanos.git
if %errorlevel% neq 0 (
    echo ✗ Error al agregar remote
    pause
    exit /b 1
)
echo ✓ Remote configurado

echo.
echo [8/8] Subiendo a GitHub...
echo.
echo ⚠️  Se abrirá el navegador para autenticación...
echo.
git push -u origin main
if %errorlevel% neq 0 (
    echo.
    echo ✗ Error al hacer push
    echo.
    echo Posibles soluciones:
    echo 1. El repositorio no existe en GitHub - Créalo primero en https://github.com/new
    echo 2. Necesitas autenticarte - Usa tus credenciales de GitHub
    echo 3. Necesitas un token de acceso - Créalo en https://github.com/settings/tokens
    echo.
    pause
    exit /b 1
)

echo.
echo ========================================
echo   ✓ Proyecto subido exitosamente!
echo ========================================
echo.
echo 🌐 URL: https://github.com/giraldo32/Recursos_humanos
echo.
echo Presiona cualquier tecla para abrir en el navegador...
pause >nul
start https://github.com/giraldo32/Recursos_humanos
