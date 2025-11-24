#!/bin/bash

echo "========================================"
echo "  Criando Topicos Kafka"
echo "========================================"
echo ""

echo "[1/4] Criando topico: endereco.cep.process"
docker exec kafka kafka-topics --create \
  --bootstrap-server localhost:9092 \
  --topic endereco.cep.process \
  --partitions 3 \
  --replication-factor 1 \
  --if-not-exists

echo ""
echo "[2/4] Criando topico: endereco.created"
docker exec kafka kafka-topics --create \
  --bootstrap-server localhost:9092 \
  --topic endereco.created \
  --partitions 3 \
  --replication-factor 1 \
  --if-not-exists

echo ""
echo "[3/4] Criando topico: endereco.updated"
docker exec kafka kafka-topics --create \
  --bootstrap-server localhost:9092 \
  --topic endereco.updated \
  --partitions 3 \
  --replication-factor 1 \
  --if-not-exists

echo ""
echo "[4/4] Criando topico: endereco.deleted"
docker exec kafka kafka-topics --create \
  --bootstrap-server localhost:9092 \
  --topic endereco.deleted \
  --partitions 3 \
  --replication-factor 1 \
  --if-not-exists

echo ""
echo "========================================"
echo "  Listando Topicos Criados"
echo "========================================"
docker exec kafka kafka-topics --list --bootstrap-server localhost:9092

echo ""
echo "========================================"
echo "  Topicos Criados com Sucesso!"
echo "========================================"
echo ""
echo "Acesse o Kafdrop para visualizar:"
echo "http://localhost:9000"
echo ""

