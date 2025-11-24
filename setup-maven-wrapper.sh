#!/bin/bash

echo "========================================"
echo "  Configurando Maven Wrapper"
echo "========================================"
echo ""

echo "Baixando arquivos do Maven Wrapper..."
echo ""

# Baixar mvnw.cmd
echo "[1/3] Baixando mvnw.cmd..."
curl -o mvnw.cmd https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw.cmd
if [ $? -ne 0 ]; then
    echo "[ERRO] Falha ao baixar mvnw.cmd"
    exit 1
fi
echo "[OK] mvnw.cmd baixado"

# Baixar mvnw
echo "[2/3] Baixando mvnw..."
curl -o mvnw https://raw.githubusercontent.com/takari/maven-wrapper/master/mvnw
if [ $? -ne 0 ]; then
    echo "[ERRO] Falha ao baixar mvnw"
    exit 1
fi
chmod +x mvnw
echo "[OK] mvnw baixado"

# Criar diretório .mvn/wrapper se não existir
if [ ! -d ".mvn/wrapper" ]; then
    echo "[3/3] Criando diretório .mvn/wrapper..."
    mkdir -p .mvn/wrapper
fi

# Verificar se maven-wrapper.properties já existe
if [ -f ".mvn/wrapper/maven-wrapper.properties" ]; then
    echo "[OK] maven-wrapper.properties já existe"
else
    echo "[3/3] Criando maven-wrapper.properties..."
    cat > .mvn/wrapper/maven-wrapper.properties << EOF
distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.5/apache-maven-3.9.5-bin.zip
wrapperUrl=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar
EOF
    echo "[OK] maven-wrapper.properties criado"
fi

echo ""
echo "========================================"
echo "  Maven Wrapper configurado!"
echo "========================================"
echo ""
echo "Agora você pode executar:"
echo "  ./mvnw clean install"
echo "  ./mvnw spring-boot:run"
echo ""
echo "Ou simplesmente execute:"
echo "  ./run.sh"
echo ""

