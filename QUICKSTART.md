# ? Guia Rápido de Início

## Método 1: Execução Automática (Recomendado)

### Windows:
```bash
# Simplesmente execute o script
run.bat
```

### Linux/Mac:
```bash
# Dar permissão de execução
chmod +x run.sh

# Executar
./run.sh
```

O script irá:
- ? Verificar se Java está instalado
- ? Verificar se Maven está instalado (ou usar Maven Wrapper)
- ? Verificar se MongoDB está rodando
- ? Compilar o projeto
- ? Iniciar a aplicação

---

## Método 2: Docker (Mais Fácil)

Se você tem Docker instalado, esta é a forma mais simples:

```bash
# 1. Subir MongoDB com dados iniciais
cd scripts
docker-compose up -d

# 2. Voltar para raiz e executar
cd ..
run.bat  # Windows
./run.sh # Linux/Mac
```

**Acessos:**
- ? API: http://localhost:8080/api/enderecos
- ? Swagger UI: http://localhost:8080/swagger-ui.html
- ? OpenAPI Docs: http://localhost:8080/api-docs
- ?? Mongo Express: http://localhost:8081 (admin/admin)
- ?? Health Check: http://localhost:8080/actuator/health

---

## Método 3: Manual

### Passo 1: Instalar Dependências

#### Java 21
- Windows: https://adoptium.net/
- Linux: `sudo apt-get install openjdk-21-jdk`
- Mac: `brew install openjdk@21`

#### Maven (Opcional)
- Windows: `choco install maven`
- Linux: `sudo apt-get install maven`
- Mac: `brew install maven`

#### MongoDB
- Windows: https://www.mongodb.com/try/download/community
- Linux: `sudo apt-get install mongodb`
- Mac: `brew install mongodb-community`

### Passo 2: Iniciar MongoDB

```bash
# Windows (como serviço)
net start MongoDB

# Linux
sudo systemctl start mongod

# Mac
brew services start mongodb-community

# Ou use Docker
cd scripts
docker-compose up -d
```

### Passo 3: Inserir Dados (Opcional)

```bash
mongosh mongodb://localhost:27017/enderecos scripts/insert-enderecos.js
```

### Passo 4: Compilar e Executar

```bash
# Com Maven
mvn clean install
mvn spring-boot:run

# Ou com Maven Wrapper (Windows)
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run

# Ou com Maven Wrapper (Linux/Mac)
./mvnw clean install
./mvnw spring-boot:run
```

---

## ? Testar a API

### Usando curl:

```bash
# Health Check
curl http://localhost:8080/actuator/health

# Listar endereços
curl http://localhost:8080/api/enderecos

# Criar endereço
curl -X POST http://localhost:8080/api/enderecos \
  -H "Content-Type: application/json" \
  -d '{
    "cep": "01310-100",
    "logradouro": "Avenida Paulista",
    "bairro": "Bela Vista",
    "localidade": "São Paulo",
    "uf": "SP",
    "estado": "São Paulo",
    "regiao": "Sudeste"
  }'

# Buscar por CEP
curl http://localhost:8080/api/enderecos/cep/01310-100
```

### Usando navegador:

Abra no navegador:
- http://localhost:8080/api/enderecos
- http://localhost:8080/actuator/health

### Usando arquivo HTTP:

Se você usa VS Code com REST Client:
1. Abra `scripts/api-examples.http`
2. Clique em "Send Request" acima de cada requisição

---

## ? Problemas?

### Erro: "mvn não é reconhecido"
**Solução:** Use o script `run.bat` ou `run.sh` que detecta automaticamente

### Erro: "Connection refused"
**Solução:** MongoDB não está rodando. Execute:
```bash
cd scripts
docker-compose up -d
```

### Erro: "Port 8080 already in use"
**Solução:** Mude a porta em `src/main/resources/application.yml`:
```yaml
server:
  port: 8081
```

### Mais problemas?
Consulte o arquivo `TROUBLESHOOTING.md` para soluções detalhadas.

---

## ? Próximos Passos

1. ? Aplicação rodando
2. ? Leia a documentação completa em `README.md`
3. ?? Explore os comandos MongoDB em `scripts/mongodb-commands.md`
4. ? Teste os endpoints usando `scripts/api-examples.http`
5. ? Configure Docker para desenvolvimento em `scripts/docker-compose.yml`

---

## ? Estrutura do Projeto

```
mongodb/
??? run.bat                    # Script de execução (Windows)
??? run.sh                     # Script de execução (Linux/Mac)
??? QUICKSTART.md             # Este arquivo
??? README.md                 # Documentação completa
??? TROUBLESHOOTING.md        # Solução de problemas
??? pom.xml                   # Configuração Maven
??? src/                      # Código fonte
?   ??? main/
?       ??? java/             # Classes Java
?       ??? resources/        # Configurações
??? scripts/                  # Scripts úteis
    ??? docker-compose.yml    # Docker MongoDB
    ??? insert-enderecos.js   # Inserir dados
    ??? mongodb-commands.md   # Comandos MongoDB
    ??? api-examples.http     # Exemplos de API
```

---

## ? Dicas

- Use Docker para evitar problemas de instalação
- Use o script `run.bat` ou `run.sh` para execução automática
- Acesse Mongo Express (http://localhost:8081) para visualizar dados
- Use o arquivo `api-examples.http` para testar a API facilmente
- Consulte `TROUBLESHOOTING.md` se encontrar problemas

**Boa sorte! ?**

