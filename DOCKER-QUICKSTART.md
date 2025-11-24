# 🚀 Docker Quick Start

## ⚡ Início Rápido (3 passos)

### **Passo 1: Iniciar Serviços**

```bash
# Windows
docker-start.bat

# Linux/Mac
chmod +x docker-start.sh
./docker-start.sh
```

### **Passo 2: Criar Tópicos Kafka**

```bash
# Windows
docker-create-topics.bat

# Linux/Mac
chmod +x docker-create-topics.sh
./docker-create-topics.sh
```

### **Passo 3: Iniciar Aplicação**

```bash
mvn spring-boot:run
```

---

## 🌐 Acessos

| Serviço | URL | Credenciais |
|---------|-----|-------------|
| **API REST** | http://localhost:8080/api/enderecos | - |
| **Swagger** | http://localhost:8080/swagger-ui.html | - |
| **Kafdrop** | http://localhost:9000 | - |
| **Mongo Express** | http://localhost:8081 | admin/admin |

---

## 🧪 Testar

```bash
# Processar CEPs
curl -X POST http://localhost:8080/api/enderecos/processar-ceps \
  -H "Content-Type: application/json" \
  -d '{"ceps": ["01310100", "20040020"]}'

# Ver mensagens no Kafdrop
# Abra: http://localhost:9000
```

---

## 📚 Documentação Completa

Leia **`DOCKER-GUIDE.md`** para:
- Comandos avançados
- Troubleshooting
- Configurações
- Monitoramento

---

**Pronto para usar! 🎉**

