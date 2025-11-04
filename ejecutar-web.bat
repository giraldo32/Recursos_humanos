@echo off
echo ========================================
echo Ejecutando Servidor Web de Funcionarios...
echo ========================================
echo.

java -cp "%~dp0bin;%~dp0lib\*" com.myorg.funcionarios.server.WebServer
