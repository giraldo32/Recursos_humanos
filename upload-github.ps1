# Script PowerShell para subir el proyecto a GitHub
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Subiendo proyecto a GitHub" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Cambiar al directorio del script
$scriptPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $scriptPath

# 1. Inicializar Git
Write-Host "[1/8] Inicializando repositorio Git..." -ForegroundColor Yellow
git init
Write-Host "OK Git inicializado" -ForegroundColor Green

# 2. Configurar usuario
Write-Host "`n[2/8] Configurando usuario Git..." -ForegroundColor Yellow
git config user.name "giraldo32"
git config user.email "giraldo32@users.noreply.github.com"
Write-Host "OK Usuario configurado" -ForegroundColor Green

# 3. Actualizar README
Write-Host "`n[3/8] Verificando README..." -ForegroundColor Yellow
if (Test-Path "README_NUEVO.md") {
    Remove-Item "README.md" -Force -ErrorAction SilentlyContinue
    Rename-Item "README_NUEVO.md" "README.md"
    Write-Host "OK README actualizado" -ForegroundColor Green
} else {
    Write-Host "OK README ya actualizado" -ForegroundColor Green
}

# 4. Agregar archivos
Write-Host "`n[4/8] Agregando archivos..." -ForegroundColor Yellow
git add .
Write-Host "OK Archivos agregados" -ForegroundColor Green

# 5. Crear commit
Write-Host "`n[5/8] Creando commit..." -ForegroundColor Yellow
git commit -m "Primer commit: Sistema de gestion de funcionarios con PostgreSQL"
Write-Host "OK Commit creado" -ForegroundColor Green

# 6. Configurar rama main
Write-Host "`n[6/8] Configurando rama main..." -ForegroundColor Yellow
git branch -M main
Write-Host "OK Rama configurada" -ForegroundColor Green

# 7. Agregar remote
Write-Host "`n[7/8] Conectando con GitHub..." -ForegroundColor Yellow
git remote remove origin 2>$null
git remote add origin https://github.com/giraldo32/Recursos_humanos.git
Write-Host "OK Remote configurado" -ForegroundColor Green

# 8. Push a GitHub
Write-Host "`n[8/8] Subiendo a GitHub..." -ForegroundColor Yellow
Write-Host ""
Write-Host "IMPORTANTE: Necesitaras autenticarte" -ForegroundColor Magenta
Write-Host "Usuario: giraldo32" -ForegroundColor White
Write-Host "Password: Tu token de GitHub" -ForegroundColor White
Write-Host ""

git push -u origin main

if ($LASTEXITCODE -eq 0) {
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Green
    Write-Host "   Proyecto subido exitosamente!" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "URL: https://github.com/giraldo32/Recursos_humanos" -ForegroundColor Cyan
    Write-Host ""
    Start-Process "https://github.com/giraldo32/Recursos_humanos"
} else {
    Write-Host ""
    Write-Host "Error al subir" -ForegroundColor Red
    Write-Host "Crea el repositorio en: https://github.com/new" -ForegroundColor Yellow
}

Write-Host ""
Write-Host "Presiona Enter para salir..."
Read-Host
