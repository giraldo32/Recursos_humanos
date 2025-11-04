@echo off
echo ========================================
echo Compilando Sistema Web de Funcionarios...
echo ========================================
echo.

REM Crear directorio bin si no existe
if not exist bin mkdir bin

javac -encoding UTF-8 -cp "lib\*" -d bin src\com\myorg\util\DBUtil.java src\com\myorg\funcionarios\Main.java src\com\myorg\funcionarios\models\Funcionario.java src\com\myorg\funcionarios\controllers\FuncionarioController.java src\com\myorg\funcionarios\repositories\FuncionarioRepository.java src\com\myorg\funcionarios\services\FuncionarioService.java src\com\myorg\funcionarios\server\WebServer.java 2>errores.txt

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo ✓ Compilacion exitosa!
    echo ========================================
    echo.
    if exist errores.txt del errores.txt
) else (
    echo.
    echo ========================================
    echo ✗ Error en la compilacion:
    echo ========================================
    type errores.txt
    echo ========================================
)

pause
