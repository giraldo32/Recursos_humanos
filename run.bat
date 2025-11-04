@echo off
echo ========================================
echo Compilar y Ejecutar - Sistema de Funcionarios
echo ========================================
echo.

REM Crear directorio bin si no existe
if not exist bin mkdir bin

echo [1/2] Compilando proyecto...
javac -encoding UTF-8 -d bin src\com\myorg\funcionarios\Main.java src\com\myorg\funcionarios\models\Funcionario.java src\com\myorg\funcionarios\controllers\FuncionarioController.java src\com\myorg\funcionarios\services\FuncionarioService.java 2>errores.txt

if %ERRORLEVEL% EQU 0 (
    echo ✓ Compilacion exitosa!
    if exist errores.txt del errores.txt
    echo.
    echo [2/2] Ejecutando programa...
    echo ========================================
    echo.
    java -cp "%~dp0bin" com.myorg.funcionarios.Main
    echo.
    echo ========================================
    echo Programa finalizado.
    echo ========================================
) else (
    echo ✗ Error en la compilacion:
    echo ========================================
    type errores.txt
    echo ========================================
)

echo.
pause
