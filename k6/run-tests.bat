@echo off
echo ========================================
echo   K6 Load Testing - MongoDB API
echo ========================================
echo.

:menu
echo Escolha o tipo de teste:
echo.
echo 1. Teste Basico (3 minutos)
echo 2. Teste Avancado com Multiplos Cenarios (5 minutos)
echo 3. Teste de Stress (30 minutos)
echo 4. Teste Rapido (30 segundos)
echo 5. Verificar se API esta rodando
echo 6. Instalar K6
echo 0. Sair
echo.
set /p choice="Digite sua escolha: "

if "%choice%"=="1" goto basic
if "%choice%"=="2" goto advanced
if "%choice%"=="3" goto stress
if "%choice%"=="4" goto quick
if "%choice%"=="5" goto check
if "%choice%"=="6" goto install
if "%choice%"=="0" goto end

echo Opcao invalida!
goto menu

:basic
echo.
echo Executando teste basico...
k6 run load-test-basic.js
goto menu

:advanced
echo.
echo Executando teste avancado...
k6 run load-test-advanced.js
goto menu

:stress
echo.
echo AVISO: Este teste levara aproximadamente 30 minutos!
set /p confirm="Deseja continuar? (S/N): "
if /i "%confirm%"=="S" (
    k6 run stress-test.js
)
goto menu

:quick
echo.
echo Executando teste rapido...
k6 run --duration 30s --vus 10 load-test-basic.js
goto menu

:check
echo.
echo Verificando se a API esta rodando...
curl -s http://localhost:8080/actuator/health
if %errorlevel% equ 0 (
    echo.
    echo [OK] API esta rodando!
) else (
    echo.
    echo [ERRO] API nao esta respondendo!
    echo Certifique-se de que a aplicacao esta rodando em http://localhost:8080
)
echo.
pause
goto menu

:install
echo.
echo Instalando K6...
echo.
echo Opcao 1: Usando Chocolatey
echo   choco install k6
echo.
echo Opcao 2: Usando Winget
echo   winget install k6
echo.
echo Opcao 3: Download manual
echo   https://k6.io/docs/get-started/installation/
echo.
pause
goto menu

:end
echo.
echo Encerrando...
exit /b 0

