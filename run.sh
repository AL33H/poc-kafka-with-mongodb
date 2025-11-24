#!/bin/bash

echo "========================================"
echo "  Spring Boot MongoDB Application"
echo "========================================"
echo ""

# Verificar se Java está instalado
if ! command -v java &> /dev/null; then
    echo "[ERRO] Java não encontrado!"
    echo "Por favor, instale Java 21 antes de continuar."
    echo "Download: https://adoptium.net/"
    exit 1
fi

echo "[OK] Java encontrado"
echo ""

# Verificar se Maven está instalado
if ! command -v mvn &> /dev/null; then
    echo "[AVISO] Maven não encontrado. Tentando usar Maven Wrapper..."
    
    # Verificar se Maven Wrapper existe
    if [ -f "./mvnw" ]; then
        echo "[OK] Maven Wrapper encontrado"
        MVN_CMD="./mvnw"
        chmod +x ./mvnw
    else
        echo "[ERRO] Maven Wrapper não encontrado!"
        echo ""
        echo "Opções:"
        echo "1. Instale Maven: https://maven.apache.org/download.cgi"
        echo "2. Ou baixe o Maven Wrapper executando:"
        echo "   curl -o mvnw https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw"
        echo "   chmod +x mvnw"
        exit 1
    fi
else
    echo "[OK] Maven encontrado"
    MVN_CMD="mvn"
fi

echo ""
echo "========================================"
echo "  Verificando MongoDB"
echo "========================================"
echo ""

# Verificar se MongoDB está rodando
if ! mongosh --eval "db.version()" &> /dev/null; then
    echo "[AVISO] MongoDB não está rodando ou não está instalado"
    echo ""
    echo "Opções:"
    echo "1. Inicie o MongoDB localmente"
    echo "2. Ou use Docker: cd scripts && docker-compose up -d"
    echo ""
    read -p "Deseja continuar mesmo assim? (y/n) " -n 1 -r
    echo ""
    if [[ ! $REPLY =~ ^[Yy]$ ]]; then
        exit 1
    fi
else
    echo "[OK] MongoDB está rodando"
fi

echo ""
echo "========================================"
echo "  Compilando o projeto"
echo "========================================"
echo ""

$MVN_CMD clean install -DskipTests
if [ $? -ne 0 ]; then
    echo "[ERRO] Falha na compilação!"
    exit 1
fi

echo ""
echo "[OK] Compilação concluída com sucesso!"
echo ""
echo "========================================"
echo "  Iniciando a aplicação"
echo "========================================"
echo ""
echo "A aplicação estará disponível em:"
echo "  - API: http://localhost:8080/api/enderecos"
echo "  - Actuator: http://localhost:8080/actuator/health"
echo ""
echo "Pressione Ctrl+C para parar a aplicação"
echo ""

$MVN_CMD spring-boot:run

