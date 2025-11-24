@echo off
echo ========================================
echo   Spring Boot MongoDB Application
echo ========================================
echo.

REM Verificar se Java está instalado
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [ERRO] Java nao encontrado!
    echo Por favor, instale Java 21 antes de continuar.
    echo Download: https://adoptium.net/
    pause
    exit /b 1
)

echo [OK] Java encontrado
echo.

REM Verificar se Maven está instalado
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo [AVISO] Maven nao encontrado. Tentando usar Maven Wrapper...
    
    REM Verificar se Maven Wrapper existe
    if exist mvnw.cmd (
        echo [OK] Maven Wrapper encontrado
        set MVN_CMD=mvnw.cmd
    ) else (
        echo [ERRO] Maven Wrapper nao encontrado!
        echo.
        echo Opcoes:
        echo 1. Instale Maven: https://maven.apache.org/download.cgi
        echo 2. Ou baixe o Maven Wrapper executando:
        echo    powershell -Command "Invoke-WebRequest -Uri https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw.cmd -OutFile mvnw.cmd"
        pause
        exit /b 1
    )
) else (
    echo [OK] Maven encontrado
    set MVN_CMD=mvn
)

echo.
echo ========================================
echo   Verificando MongoDB
echo ========================================
echo.

REM Verificar se MongoDB está rodando
mongosh --eval "db.version()" >nul 2>&1
if %errorlevel% neq 0 (
    echo [AVISO] MongoDB nao esta rodando ou nao esta instalado
    echo.
    echo Opcoes:
    echo 1. Inicie o MongoDB localmente
    echo 2. Ou use Docker: cd scripts ^&^& docker-compose up -d
    echo.
    choice /C YN /M "Deseja continuar mesmo assim"
    if errorlevel 2 exit /b 1
) else (
    echo [OK] MongoDB esta rodando
)

echo.
echo ========================================
echo   Compilando o projeto
echo ========================================
echo.

call %MVN_CMD% clean install -DskipTests
if %errorlevel% neq 0 (
    echo [ERRO] Falha na compilacao!
    pause
    exit /b 1
)

echo.
echo [OK] Compilacao concluida com sucesso!
echo.
echo ========================================
echo   Iniciando a aplicacao
echo ========================================
echo.
echo A aplicacao estara disponivel em:
echo   - API: http://localhost:8080/api/enderecos
echo   - Actuator: http://localhost:8080/actuator/health
echo.
echo Pressione Ctrl+C para parar a aplicacao
echo.

call %MVN_CMD% spring-boot:run

