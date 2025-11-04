# Script PowerShell para subir el proyecto a GitHub
# Recursos Humanos - giraldo32

Write-Host "========================================" -ForegroundColor Cyan
Write-Host "   Subiendo proyecto a GitHub" -ForegroundColor Cyan
Write-Host "========================================" -ForegroundColor Cyan
Write-Host ""

# Cambiar al directorio del proyecto
$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectPath

try {
    # 1. Inicializar Git
    Write-Host "[1/8] Inicializando repositorio Git..." -ForegroundColor Yellow
    git init 2>&1 | Out-Null
    Write-Host "✓ Git inicializado" -ForegroundColor Green
    
    # 2. Configurar usuario
    Write-Host "`n[2/8] Configurando usuario Git..." -ForegroundColor Yellow
    git config user.name "giraldo32"
    git config user.email "giraldo32@users.noreply.github.com"
    Write-Host "✓ Usuario configurado" -ForegroundColor Green
    
    # 3. Actualizar README
    Write-Host "`n[3/8] Verificando README..." -ForegroundColor Yellow
    if (Test-Path "README_NUEVO.md") {
        Remove-Item "README.md" -Force -ErrorAction SilentlyContinue
        Rename-Item "README_NUEVO.md" "README.md"
        Write-Host "✓ README actualizado" -ForegroundColor Green
    } else {
        Write-Host "✓ README ya está actualizado" -ForegroundColor Green
    }
    
    # 4. Agregar archivos
    Write-Host "`n[4/8] Agregando archivos al repositorio..." -ForegroundColor Yellow
    git add .
    Write-Host "✓ Archivos agregados" -ForegroundColor Green
    
    # 5. Crear commit
    Write-Host "`n[5/8] Creando commit inicial..." -ForegroundColor Yellow
    git commit -m "🎉 Primer commit: Sistema de gestión de funcionarios con PostgreSQL"
    Write-Host "✓ Commit creado" -ForegroundColor Green
    
    # 6. Configurar rama main
    Write-Host "`n[6/8] Configurando rama principal..." -ForegroundColor Yellow
    git branch -M main
    Write-Host "✓ Rama main configurada" -ForegroundColor Green
    
    # 7. Agregar remote
    Write-Host "`n[7/8] Conectando con GitHub..." -ForegroundColor Yellow
    git remote remove origin 2>$null
    git remote add origin https://github.com/giraldo32/Recursos_humanos.git
    Write-Host "✓ Remote configurado" -ForegroundColor Green
    
    # 8. Push a GitHub
    Write-Host "`n[8/8] Subiendo a GitHub..." -ForegroundColor Yellow
    Write-Host ""
    Write-Host "⚠️  IMPORTANTE: Necesitarás autenticarte con GitHub" -ForegroundColor Magenta
    Write-Host "   Usuario: giraldo32" -ForegroundColor White
    Write-Host "   Contraseña: Tu token de acceso personal" -ForegroundColor White
    Write-Host ""
    
    git push -u origin main
    
    Write-Host ""
    Write-Host "========================================" -ForegroundColor Green
    Write-Host "   ✓ Proyecto subido exitosamente!" -ForegroundColor Green
    Write-Host "========================================" -ForegroundColor Green
    Write-Host ""
    Write-Host "🌐 URL: https://github.com/giraldo32/Recursos_humanos" -ForegroundColor Cyan
    Write-Host ""
    
    # Abrir en navegador
    $response = Read-Host "¿Abrir en el navegador? (S/N)"
    if ($response -eq 'S' -or $response -eq 's') {
        Start-Process "https://github.com/giraldo32/Recursos_humanos"
    }
    
} catch {
    Write-Host ""
    Write-Host "✗ Error: $_" -ForegroundColor Red
    Write-Host ""
    Write-Host "Posibles soluciones:" -ForegroundColor Yellow
    Write-Host "1. Crea el repositorio primero en: https://github.com/new" -ForegroundColor White
    Write-Host "2. Obtén un token en: https://github.com/settings/tokens" -ForegroundColor White
    Write-Host "3. Verifica tu conexión a internet" -ForegroundColor White
    Write-Host ""
    Read-Host "Presiona Enter para continuar"
    exit 1
}
