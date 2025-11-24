# 🐳 Guia Docker - API de Endereços

## 📋 Visão Geral

Este projeto utiliza Docker Compose para orquestrar os seguintes serviços:

| Serviço | Porta | Descrição | Acesso |
|---------|-------|-----------|--------|
| **MongoDB** | 27017 | Banco de dados NoSQL | `mongodb://localhost:27017/enderecos` |
| **Mongo Express** | 8081 | Interface web para MongoDB | http://localhost:8081 (admin/admin) |
| **Kafka** | 9092 | Broker de mensagens | `localhost:9092` |
| **Zookeeper** | 2181 | Coordenação do Kafka | `localhost:2181` |
| **Kafdrop** | 9000 | Interface web para Kafka | http://localhost:9000 |

---

## 🚀 Início Rápido

### **Opção 1: Scripts Automatizados (Recomendado)**

#### Windows:
```bash
# Iniciar todos os serviços
docker-start.bat

# Criar tópicos Kafka
docker-create-topics.bat
```

#### Linux/Mac:
```bash
# Dar permissão de execução
chmod +x docker-start.sh docker-create-topics.sh

# Iniciar todos os serviços
./docker-start.sh

# Criar tópicos Kafka
./docker-create-topics.sh
```

### **Opção 2: Comandos Manuais**

```bash
# Iniciar serviços
docker-compose up -d

# Ver logs
docker-compose logs -f

# Parar serviços
docker-compose down

# Parar e remover volumes
docker-compose down -v
```

---

## 📊 Tópicos Kafka

Os seguintes tópicos são criados automaticamente pelo script:

| Tópico | Partições | Descrição |
|--------|-----------|-----------|
| `endereco.cep.process` | 3 | Processamento assíncrono de CEPs |
| `endereco.created` | 3 | Eventos de criação de endereço |
| `endereco.updated` | 3 | Eventos de atualização de endereço |
| `endereco.deleted` | 3 | Eventos de deleção de endereço |

---

## 🔍 Comandos Úteis

### **Kafka**

```bash
# Listar tópicos
docker exec kafka kafka-topics --list --bootstrap-server localhost:9092

# Descrever um tópico
docker exec kafka kafka-topics --describe --topic endereco.cep.process --bootstrap-server localhost:9092

# Produzir mensagem manualmente
docker exec -it kafka kafka-console-producer --bootstrap-server localhost:9092 --topic endereco.cep.process

# Consumir mensagens
docker exec -it kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic endereco.cep.process --from-beginning

# Deletar um tópico
docker exec kafka kafka-topics --delete --topic nome-do-topico --bootstrap-server localhost:9092
```

### **MongoDB**

```bash
# Acessar MongoDB Shell
docker exec -it mongodb mongosh

# Dentro do mongosh:
use enderecos
db.enderecos.find()
db.enderecos.countDocuments()
```

### **Docker Compose**

```bash
# Ver status dos containers
docker-compose ps

# Ver logs de todos os serviços
docker-compose logs -f

# Ver logs de um serviço específico
docker-compose logs -f kafka

# Reiniciar um serviço
docker-compose restart kafka

# Parar um serviço específico
docker-compose stop kafka

# Iniciar um serviço específico
docker-compose start kafka

# Remover containers, networks e volumes
docker-compose down -v
```

---

## 🌐 Interfaces Web

### **Kafdrop (Kafka UI)**

**URL:** http://localhost:9000

**Funcionalidades:**
- ✅ Visualizar tópicos
- ✅ Ver mensagens em tempo real
- ✅ Inspecionar consumer groups
- ✅ Ver configurações de brokers
- ✅ Buscar mensagens por chave/valor

### **Mongo Express (MongoDB UI)**

**URL:** http://localhost:8081  
**Usuário:** `admin`  
**Senha:** `admin`

**Funcionalidades:**
- ✅ Visualizar databases e collections
- ✅ Executar queries
- ✅ Inserir/editar/deletar documentos
- ✅ Importar/exportar dados
- ✅ Ver índices

---

## 🔧 Configuração Avançada

### **Alterar Portas**

Edite o arquivo `docker-compose.yml`:

```yaml
services:
  kafka:
    ports:
      - "9092:9092"  # Altere para "9094:9092" se a porta 9092 estiver em uso
```

### **Aumentar Memória do Kafka**

```yaml
services:
  kafka:
    environment:
      KAFKA_HEAP_OPTS: "-Xmx1G -Xms1G"
```

### **Persistir Dados do Kafka**

```yaml
services:
  kafka:
    volumes:
      - kafka_data:/var/lib/kafka/data

volumes:
  kafka_data:
    driver: local
```

---

## 🐛 Troubleshooting

### **Problema: Kafka não inicia**

**Solução 1:** Verificar se Zookeeper está rodando
```bash
docker-compose logs zookeeper
```

**Solução 2:** Limpar volumes e reiniciar
```bash
docker-compose down -v
docker-compose up -d
```

### **Problema: Porta já em uso**

**Erro:** `Bind for 0.0.0.0:9092 failed: port is already allocated`

**Solução:** Alterar a porta no `docker-compose.yml` ou parar o processo que está usando a porta:

```bash
# Windows
netstat -ano | findstr :9092
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :9092
kill -9 <PID>
```

### **Problema: Kafdrop não conecta ao Kafka**

**Solução:** Verificar se o Kafka está saudável
```bash
docker exec kafka kafka-broker-api-versions --bootstrap-server localhost:9092
```

### **Problema: MongoDB não aceita conexões**

**Solução:** Verificar logs e health check
```bash
docker-compose logs mongodb
docker exec mongodb mongosh --eval "db.adminCommand('ping')"
```

---

## 📈 Monitoramento

### **Health Checks**

Todos os serviços possuem health checks configurados:

```bash
# Ver status de saúde
docker-compose ps

# Inspecionar health check de um serviço
docker inspect --format='{{json .State.Health}}' kafka
```

### **Métricas do Kafka**

Acesse o Kafdrop em http://localhost:9000 para visualizar:
- Throughput de mensagens
- Lag de consumers
- Tamanho dos tópicos
- Partições e réplicas

---

## 🔄 Backup e Restore

### **MongoDB**

```bash
# Backup
docker exec mongodb mongodump --db enderecos --out /backup
docker cp mongodb:/backup ./backup

# Restore
docker cp ./backup mongodb:/backup
docker exec mongodb mongorestore --db enderecos /backup/enderecos
```

### **Kafka (Exportar Mensagens)**

```bash
# Exportar mensagens de um tópico
docker exec kafka kafka-console-consumer \
  --bootstrap-server localhost:9092 \
  --topic endereco.created \
  --from-beginning \
  --max-messages 1000 > mensagens.json
```

---

## 🎯 Próximos Passos

1. ✅ Docker Compose configurado
2. ✅ Serviços iniciados
3. ✅ Tópicos Kafka criados
4. ⏳ Iniciar aplicação Spring Boot (`mvn spring-boot:run`)
5. ⏳ Testar endpoint `/api/enderecos/processar-ceps`
6. ⏳ Visualizar mensagens no Kafdrop

---

## 📚 Recursos Adicionais

- **Kafka Documentation:** https://kafka.apache.org/documentation/
- **Kafdrop GitHub:** https://github.com/obsidiandynamics/kafdrop
- **MongoDB Documentation:** https://docs.mongodb.com/
- **Docker Compose Documentation:** https://docs.docker.com/compose/

---

**Ambiente Docker pronto para desenvolvimento! 🚀**

