@echo off
echo ========================================
echo Compilando proyecto Funcionarios...
echo ========================================

REM Crear directorio bin si no existe
if not exist bin mkdir bin

REM Compilar todos los archivos Java
javac -encoding UTF-8 -d bin src\com\myorg\funcionarios\Main.java src\com\myorg\funcionarios\models\Funcionario.java src\com\myorg\funcionarios\controllers\FuncionarioController.java src\com\myorg\funcionarios\services\FuncionarioService.java 2>errores.txt

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo Compilacion exitosa!
    echo ========================================
    echo.
    if exist errores.txt del errores.txt
) else (
    echo.
    echo ========================================
    echo Error en la compilacion. Ver errores.txt
    echo ========================================
    echo.
    type errores.txt
)

pause
