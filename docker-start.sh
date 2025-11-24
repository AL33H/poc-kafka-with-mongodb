#!/bin/bash

echo "========================================"
echo "  Iniciando Servicos Docker"
echo "========================================"
echo ""

echo "[1/3] Parando containers antigos..."
docker-compose down

echo ""
echo "[2/3] Iniciando containers..."
docker-compose up -d

echo ""
echo "[3/3] Aguardando servicos ficarem prontos..."
sleep 10

echo ""
echo "========================================"
echo "  Status dos Servicos"
echo "========================================"
docker-compose ps

echo ""
echo "========================================"
echo "  Acessos Disponiveis"
echo "========================================"
echo ""
echo "  MongoDB:        mongodb://localhost:27017/enderecos"
echo "  Mongo Express:  http://localhost:8081 (admin/admin)"
echo "  Kafka:          localhost:9092"
echo "  Kafdrop:        http://localhost:9000"
echo "  Zookeeper:      localhost:2181"
echo ""
echo "========================================"
echo "  Proximos Passos"
echo "========================================"
echo ""
echo "1. Criar topicos Kafka:"
echo "   ./docker-create-topics.sh"
echo ""
echo "2. Ver logs:"
echo "   docker-compose logs -f"
echo ""
echo "3. Parar servicos:"
echo "   docker-compose down"
echo ""

