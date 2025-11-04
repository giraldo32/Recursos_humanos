@echo off
echo ========================================
echo Compilar y Ejecutar - Sistema Web de Funcionarios
echo ========================================
echo.

REM Crear directorio bin si no existe
if not exist bin mkdir bin

echo [1/3] Compilando proyecto...
javac -encoding UTF-8 -cp "lib\*" -d bin src\com\myorg\util\DBUtil.java src\com\myorg\funcionarios\Main.java src\com\myorg\funcionarios\models\Funcionario.java src\com\myorg\funcionarios\controllers\FuncionarioController.java src\com\myorg\funcionarios\repositories\FuncionarioRepository.java src\com\myorg\funcionarios\services\FuncionarioService.java src\com\myorg\funcionarios\server\WebServer.java 2>errores.txt

if %ERRORLEVEL% EQU 0 (
    echo ✓ Compilacion exitosa!
    if exist errores.txt del errores.txt
    echo.
    echo [2/3] Preparando servidor web...
    echo.
    echo [3/3] Iniciando servidor web...
    echo ========================================
    echo.
    java -cp "%~dp0bin;%~dp0lib\*" com.myorg.funcionarios.server.WebServer
) else (
    echo ✗ Error en la compilacion:
    echo ========================================
    type errores.txt
    echo ========================================
    pause
)
