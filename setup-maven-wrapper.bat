@echo off
echo ========================================
echo   Configurando Maven Wrapper
echo ========================================
echo.

echo Baixando arquivos do Maven Wrapper...
echo.

REM Baixar mvnw.cmd
echo [1/3] Baixando mvnw.cmd...
powershell -Command "Invoke-WebRequest -Uri 'https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw.cmd' -OutFile 'mvnw.cmd'"
if %errorlevel% neq 0 (
    echo [ERRO] Falha ao baixar mvnw.cmd
    pause
    exit /b 1
)
echo [OK] mvnw.cmd baixado

REM Baixar mvnw
echo [2/3] Baixando mvnw...
powershell -Command "Invoke-WebRequest -Uri 'https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw' -OutFile 'mvnw'"
if %errorlevel% neq 0 (
    echo [ERRO] Falha ao baixar mvnw
    pause
    exit /b 1
)
echo [OK] mvnw baixado

REM Criar diretório .mvn/wrapper se não existir
if not exist ".mvn\wrapper" (
    echo [3/3] Criando diretorio .mvn/wrapper...
    mkdir .mvn\wrapper
)

REM Verificar se maven-wrapper.properties já existe
if exist ".mvn\wrapper\maven-wrapper.properties" (
    echo [OK] maven-wrapper.properties ja existe
) else (
    echo [3/3] Criando maven-wrapper.properties...
    echo distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.5/apache-maven-3.9.5-bin.zip > .mvn\wrapper\maven-wrapper.properties
    echo wrapperUrl=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar >> .mvn\wrapper\maven-wrapper.properties
    echo [OK] maven-wrapper.properties criado
)

echo.
echo ========================================
echo   Maven Wrapper configurado!
echo ========================================
echo.
echo Agora voce pode executar:
echo   .\mvnw.cmd clean install
echo   .\mvnw.cmd spring-boot:run
echo.
echo Ou simplesmente execute:
echo   run.bat
echo.
pause

