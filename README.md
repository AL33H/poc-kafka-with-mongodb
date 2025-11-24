# Projeto Spring Boot com MongoDB

Projeto Spring Boot 3.2.0 com Java 21 para gerenciamento de endereços usando MongoDB.

## ? Início Rápido

**Quer começar rapidamente?** Veja o [QUICKSTART.md](QUICKSTART.md)

**Encontrou problemas?** Consulte o [TROUBLESHOOTING.md](TROUBLESHOOTING.md)

### Execução Rápida:

```bash
# Windows
run.bat

# Linux/Mac
chmod +x run.sh
./run.sh
```

## Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.2.0**
- **Spring Data MongoDB**
- **Spring Web (REST)**
- **Spring Boot Actuator**
- **Lombok**
- **SpringDoc OpenAPI (Swagger)**
- **Maven**
- **Apache Kafka** (Mensageria)
- **K6** (Testes de Carga)

## Pré-requisitos

- Java 21 instalado
- Maven 3.6+ instalado (ou use o Maven Wrapper incluído)
- MongoDB rodando localmente na porta 27017 (ou use Docker Compose)

### Verificar instalações:

```bash
# Verificar Java
java -version

# Verificar Maven (opcional se usar Maven Wrapper)
mvn -version

# Verificar Docker (se for usar Docker)
docker --version
docker-compose --version
```

## Configuração do MongoDB

Por padrão, a aplicação se conecta ao MongoDB em:
- Host: localhost
- Porta: 27017
- Database: enderecos

Para alterar, edite o arquivo `src/main/resources/application.yml`.

## Como Executar

### Opção 1: Com Maven Instalado

```bash
# 1. Certifique-se que o MongoDB está rodando localmente
# 2. Execute o script de inserção de dados (opcional)
mongosh mongodb://localhost:27017/enderecos scripts/insert-enderecos.js

# 3. Compilar o projeto
mvn clean install

# 4. Executar a aplicação
mvn spring-boot:run
```

### Opção 1B: Sem Maven (usando Maven Wrapper)

```bash
# Windows
.\mvnw.cmd clean install
.\mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw clean install
./mvnw spring-boot:run
```

### Opção 2: MongoDB com Docker

```bash
# 1. Subir o MongoDB com Docker Compose
cd scripts
docker-compose up -d

# 2. Aguardar o MongoDB inicializar (dados serão inseridos automaticamente)
# 3. Voltar para a raiz do projeto
cd ..

# 4. Compilar e executar
mvn clean install
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

### ? Acessos:

- **API REST**: http://localhost:8080/api/enderecos
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI Docs**: http://localhost:8080/api-docs
- **Actuator Health**: http://localhost:8080/actuator/health
- **Mongo Express**: http://localhost:8081 (usuário: admin / senha: admin)
- **Kafdrop (Kafka UI)**: http://localhost:9000

## ? Testes de Carga (K6)

### Instalação do K6

**Windows**: `choco install k6` ou `winget install k6`
**Linux**: `sudo apt-get install k6`
**macOS**: `brew install k6`

### Executar Testes

```bash
# Windows
cd k6
run-tests.bat

# Linux/Mac
cd k6
chmod +x run-tests.sh
./run-tests.sh
```

### Tipos de Testes Disponíveis

| Teste | Duração | Usuários | Objetivo |
|-------|---------|----------|----------|
| Básico | ~3 min | 10-50 | Validar comportamento geral |
| Avançado | ~5 min | 5-50 | Simular cenário realista |
| Stress | ~30 min | 50-300 | Encontrar limites do sistema |

? **Documentação completa**: [k6/K6-GUIDE.md](k6/K6-GUIDE.md)

## ? Apache Kafka (Mensageria)

### Serviços Kafka

O Docker Compose inclui:
- **Zookeeper** (porta 2181) - Coordenação do cluster
- **Kafka** (porta 9092) - Broker de mensagens
- **Kafdrop** (porta 9000) - Interface web para visualizar tópicos

### Iniciar Kafka

```bash
cd scripts
docker-compose up -d
```

### Criar Tópicos

```bash
# Windows
cd scripts
kafka-setup.bat

# Linux/Mac
cd scripts
chmod +x kafka-setup.sh
./kafka-setup.sh
```

### Tópicos Criados

| Tópico | Descrição |
|--------|-----------|
| `endereco.created` | Eventos de criação de endereço |
| `endereco.updated` | Eventos de atualização de endereço |
| `endereco.deleted` | Eventos de deleção de endereço |
| `endereco.events` | Todos os eventos de endereço |

### Acessar Kafdrop

Interface web para visualizar tópicos e mensagens:
**http://localhost:9000**

### Comandos Úteis

```bash
# Listar tópicos
docker exec -it kafka kafka-topics --list --bootstrap-server localhost:9092

# Producer (enviar mensagens)
docker exec -it kafka kafka-console-producer --bootstrap-server localhost:9092 --topic endereco.created

# Consumer (receber mensagens)
docker exec -it kafka kafka-console-consumer --bootstrap-server localhost:9092 --topic endereco.created --from-beginning
```

? **Documentação completa**: [scripts/KAFKA-GUIDE.md](scripts/KAFKA-GUIDE.md)
? **Comandos úteis**: [scripts/kafka-commands.md](scripts/kafka-commands.md)

## Endpoints da API

### Endereços

- **GET** `/api/enderecos` - Lista todos os endereços
- **GET** `/api/enderecos/{id}` - Busca endereço por ID
- **GET** `/api/enderecos/cep/{cep}` - Busca endereço por CEP
- **POST** `/api/enderecos` - Cria novo endereço
- **PUT** `/api/enderecos/{id}` - Atualiza endereço
- **DELETE** `/api/enderecos/{id}` - Remove endereço

### Exemplo de JSON para criar endereço:

```json
{
  "cep": "62963-006",
  "logradouro": "Rua Professor Dimas Guedes Patrióta",
  "complemento": "",
  "unidade": "",
  "bairro": "08 de Setembro",
  "localidade": "Tabuleiro do Norte",
  "uf": "CE",
  "estado": "Ceará",
  "regiao": "Nordeste",
  "ibge": "2313104",
  "gia": "",
  "ddd": "88",
  "siafi": "1563"
}
```

## Actuator Endpoints

- **GET** `/actuator/health` - Status da aplicação
- **GET** `/actuator/info` - Informações da aplicação
- **GET** `/actuator/metrics` - Métricas da aplicação
- **GET** `/actuator/env` - Variáveis de ambiente

## Scripts MongoDB

### ? Diretório `scripts/`

1. **`insert-enderecos.js`** - Script para inserir endereços de exemplo
   ```bash
   mongosh mongodb://localhost:27017/enderecos scripts/insert-enderecos.js
   ```

2. **`mongodb-commands.md`** - Guia completo de comandos MongoDB

3. **`docker-compose.yml`** - Configuração Docker para MongoDB + Mongo Express
   ```bash
   cd scripts
   docker-compose up -d
   ```

4. **`init-mongo.js`** - Script de inicialização automática (usado pelo Docker)

## Estrutura do Projeto

```
mongodb/
??? src/
?   ??? main/
?       ??? java/com/example/mongodb/
?       ?   ??? config/              # Configurações (Swagger)
?       ?   ??? controller/          # Controllers REST
?       ?   ??? entity/              # Entidades MongoDB
?       ?   ??? repository/          # Repositories
?       ?   ??? MongoDbApplication.java
?       ??? resources/
?           ??? application.yml
?           ??? application.properties
??? scripts/
?   ??? docker-compose.yml           # MongoDB + Mongo Express
?   ??? insert-enderecos.js          # Script de inserção
?   ??? init-mongo.js                # Inicialização automática
?   ??? mongodb-commands.md          # Guia de comandos
?   ??? api-examples.http            # Exemplos de requisições
??? k6/                              # Testes de Carga
?   ??? load-test-basic.js           # Teste básico
?   ??? load-test-advanced.js        # Teste avançado
?   ??? stress-test.js               # Teste de stress
?   ??? run-tests.bat                # Executor (Windows)
?   ??? run-tests.sh                 # Executor (Linux/Mac)
?   ??? K6-GUIDE.md                  # Guia completo
?   ??? README.md                    # Documentação K6
??? pom.xml
??? README.md
??? SWAGGER-GUIDE.md
```

