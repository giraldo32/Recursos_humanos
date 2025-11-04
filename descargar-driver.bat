@echo off
echo ========================================
echo Descargando Driver PostgreSQL JDBC...
echo ========================================
echo.

cd lib

echo Descargando postgresql-42.7.4.jar...
powershell -Command "Invoke-WebRequest -Uri 'https://repo1.maven.org/maven2/org/postgresql/postgresql/42.7.4/postgresql-42.7.4.jar' -OutFile 'postgresql-42.7.4.jar'"

if exist postgresql-42.7.4.jar (
    echo.
    echo ========================================
    echo ✓ Driver PostgreSQL descargado exitosamente!
    echo ========================================
    echo.
    echo Ubicacion: lib\postgresql-42.7.4.jar
    echo.
) else (
    echo.
    echo ========================================
    echo ✗ Error al descargar el driver
    echo ========================================
    echo.
    echo Por favor, descarga manualmente desde:
    echo https://jdbc.postgresql.org/download/
    echo.
    echo Y copia el archivo a: lib\postgresql-42.7.4.jar
    echo.
)

cd ..
pause
