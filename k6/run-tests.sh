#!/bin/bash

echo "========================================"
echo "  K6 Load Testing - MongoDB API"
echo "========================================"
echo ""

show_menu() {
    echo "Escolha o tipo de teste:"
    echo ""
    echo "1. Teste Basico (3 minutos)"
    echo "2. Teste Avancado com Multiplos Cenarios (5 minutos)"
    echo "3. Teste de Stress (30 minutos)"
    echo "4. Teste Rapido (30 segundos)"
    echo "5. Verificar se API esta rodando"
    echo "6. Instalar K6"
    echo "0. Sair"
    echo ""
}

check_api() {
    echo ""
    echo "Verificando se a API esta rodando..."
    if curl -s http://localhost:8080/actuator/health > /dev/null; then
        echo ""
        echo "[OK] API esta rodando!"
    else
        echo ""
        echo "[ERRO] API nao esta respondendo!"
        echo "Certifique-se de que a aplicacao esta rodando em http://localhost:8080"
    fi
    echo ""
    read -p "Pressione Enter para continuar..."
}

install_k6() {
    echo ""
    echo "Instalando K6..."
    echo ""
    
    if [[ "$OSTYPE" == "linux-gnu"* ]]; then
        echo "Detectado: Linux"
        echo "Executando: sudo gpg -k && sudo gpg --no-default-keyring --keyring /usr/share/keyrings/k6-archive-keyring.gpg --keyserver hkp://keyserver.ubuntu.com:80 --recv-keys C5AD17C747E3415A3642D57D77C6C491D6AC1D69"
        sudo gpg -k
        sudo gpg --no-default-keyring --keyring /usr/share/keyrings/k6-archive-keyring.gpg --keyserver hkp://keyserver.ubuntu.com:80 --recv-keys C5AD17C747E3415A3642D57D77C6C491D6AC1D69
        echo "deb [signed-by=/usr/share/keyrings/k6-archive-keyring.gpg] https://dl.k6.io/deb stable main" | sudo tee /etc/apt/sources.list.d/k6.list
        sudo apt-get update
        sudo apt-get install k6
    elif [[ "$OSTYPE" == "darwin"* ]]; then
        echo "Detectado: macOS"
        echo "Executando: brew install k6"
        brew install k6
    else
        echo "Sistema operacional nao reconhecido"
        echo "Visite: https://k6.io/docs/get-started/installation/"
    fi
    
    echo ""
    read -p "Pressione Enter para continuar..."
}

while true; do
    show_menu
    read -p "Digite sua escolha: " choice
    
    case $choice in
        1)
            echo ""
            echo "Executando teste basico..."
            k6 run load-test-basic.js
            ;;
        2)
            echo ""
            echo "Executando teste avancado..."
            k6 run load-test-advanced.js
            ;;
        3)
            echo ""
            echo "AVISO: Este teste levara aproximadamente 30 minutos!"
            read -p "Deseja continuar? (s/n): " confirm
            if [[ $confirm == [sS] ]]; then
                k6 run stress-test.js
            fi
            ;;
        4)
            echo ""
            echo "Executando teste rapido..."
            k6 run --duration 30s --vus 10 load-test-basic.js
            ;;
        5)
            check_api
            ;;
        6)
            install_k6
            ;;
        0)
            echo ""
            echo "Encerrando..."
            exit 0
            ;;
        *)
            echo "Opcao invalida!"
            ;;
    esac
    
    echo ""
done

