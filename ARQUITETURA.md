# 🏗️ Arquitetura Hexagonal - API de Endereços

## 📋 Visão Geral

Este projeto implementa uma API de gerenciamento de endereços brasileiros utilizando **Arquitetura Hexagonal (Ports and Adapters)**, seguindo princípios de **Clean Code** e **Design Patterns**.

## 🎯 Princípios Aplicados

### **Arquitetura Hexagonal**
- **Domínio** isolado de frameworks e tecnologias
- **Portas** (interfaces) definem contratos
- **Adapters** implementam as portas
- **Inversão de dependência** (depende de abstrações, não de implementações)

### **Clean Code**
- Nomes claros e descritivos
- Métodos pequenos e focados (SRP - Single Responsibility Principle)
- DRY (Don't Repeat Yourself)
- Comentários apenas quando necessário
- Código auto-explicativo

### **Design Patterns**
- **Repository Pattern**: Abstração de persistência
- **Adapter Pattern**: Integração com sistemas externos
- **Use Case Pattern**: Lógica de negócio isolada
- **Mapper Pattern**: Conversão entre camadas
- **Value Object**: CEP como objeto imutável
- **Builder Pattern**: Construção de objetos complexos

## 📁 Estrutura do Projeto

```
src/main/java/com/example/mongodb/
│
├── domain/                          # 🎯 CAMADA DE DOMÍNIO (núcleo da aplicação)
│   ├── model/                       # Entidades de domínio
│   │   └── Endereco.java           # Entidade principal
│   ├── valueobject/                 # Value Objects
│   │   └── Cep.java                # CEP como VO imutável
│   └── port/                        # Portas (interfaces)
│       ├── input/                   # Portas de entrada (use cases)
│       │   ├── GerenciarEnderecoUseCase.java
│       │   └── ProcessarCepsUseCase.java
│       └── output/                  # Portas de saída
│           ├── EnderecoRepository.java
│           ├── CepApiClient.java
│           └── EventPublisher.java
│
├── application/                     # 🔧 CAMADA DE APLICAÇÃO
│   ├── usecase/                     # Implementação dos use cases
│   │   ├── GerenciarEnderecoUseCaseImpl.java
│   │   └── ProcessarCepsUseCaseImpl.java
│   └── service/                     # Serviços de aplicação
│       └── ProcessarCepService.java
│
├── infrastructure/                  # 🔌 CAMADA DE INFRAESTRUTURA (adapters)
│   ├── persistence/                 # Adapter de persistência (MongoDB)
│   │   ├── entity/
│   │   │   └── EnderecoEntity.java
│   │   ├── repository/
│   │   │   └── EnderecoMongoRepository.java
│   │   ├── adapter/
│   │   │   └── EnderecoRepositoryAdapter.java
│   │   └── mapper/
│   │       └── EnderecoMapper.java
│   ├── external/                    # Adapter de API externa
│   │   └── viacep/
│   │       ├── ViaCepApiAdapter.java
│   │       └── dto/
│   │           └── ViaCepResponse.java
│   ├── messaging/                   # Adapter de mensageria (Kafka)
│   │   └── kafka/
│   │       ├── KafkaEventPublisher.java
│   │       ├── consumer/
│   │       │   └── CepEventConsumer.java
│   │       └── event/
│   │           ├── CepEvent.java
│   │           └── EnderecoEvent.java
│   └── config/                      # Configurações
│       └── KafkaConfig.java
│
└── presentation/                    # 🌐 CAMADA DE APRESENTAÇÃO
    ├── controller/                  # Controllers REST
    │   └── EnderecoController.java
    ├── dto/                         # DTOs de entrada/saída
    │   ├── request/
    │   │   ├── CepListRequest.java
    │   │   └── EnderecoRequest.java
    │   └── response/
    │       ├── CepProcessamentoResponse.java
    │       └── EnderecoResponse.java
    └── mapper/                      # Mappers de apresentação
        └── EnderecoControllerMapper.java
```

## 🔄 Fluxo de Dados

### **1. Processamento Assíncrono de CEPs**

```
Cliente
  │
  ├─> POST /api/enderecos/processar-ceps
  │   Body: { "ceps": ["01310100", "20040020"] }
  │
  └─> EnderecoController (Presentation)
      │
      └─> ProcessarCepsUseCase (Application)
          │
          ├─> EnderecoRepository (verifica existência)
          └─> EventPublisher (envia para Kafka)
              │
              └─> Kafka Topic: endereco.cep.process
                  │
                  └─> CepEventConsumer (Infrastructure)
                      │
                      └─> ProcessarCepService (Application)
                          │
                          ├─> CepApiClient (busca na API ViaCEP)
                          └─> EnderecoRepository (salva no MongoDB)
```

### **2. CRUD de Endereços**

```
Cliente
  │
  ├─> POST /api/enderecos
  │
  └─> EnderecoController (Presentation)
      │
      └─> GerenciarEnderecoUseCase (Application)
          │
          ├─> EnderecoRepository (salva no MongoDB)
          └─> EventPublisher (publica evento)
```

## 🎯 Responsabilidades das Camadas

### **Domain (Domínio)**
- ✅ Regras de negócio puras
- ✅ Entidades e Value Objects
- ✅ Interfaces (portas)
- ❌ Sem dependências de frameworks
- ❌ Sem lógica de infraestrutura

### **Application (Aplicação)**
- ✅ Orquestração de casos de uso
- ✅ Lógica de aplicação
- ✅ Coordenação entre portas
- ❌ Sem detalhes de implementação

### **Infrastructure (Infraestrutura)**
- ✅ Implementação das portas
- ✅ Integração com frameworks
- ✅ Persistência, APIs externas, mensageria
- ✅ Configurações técnicas

### **Presentation (Apresentação)**
- ✅ Controllers REST
- ✅ DTOs de entrada/saída
- ✅ Validações de entrada
- ✅ Serialização/Deserialização

## 🔌 Portas e Adapters

### **Portas de Entrada (Input Ports)**
| Porta | Implementação | Descrição |
|-------|---------------|-----------|
| `GerenciarEnderecoUseCase` | `GerenciarEnderecoUseCaseImpl` | CRUD de endereços |
| `ProcessarCepsUseCase` | `ProcessarCepsUseCaseImpl` | Processamento de CEPs |

### **Portas de Saída (Output Ports)**
| Porta | Adapter | Tecnologia |
|-------|---------|------------|
| `EnderecoRepository` | `EnderecoRepositoryAdapter` | MongoDB |
| `CepApiClient` | `ViaCepApiAdapter` | API ViaCEP |
| `EventPublisher` | `KafkaEventPublisher` | Apache Kafka |

## 🎨 Design Patterns Utilizados

### **1. Repository Pattern**
```java
// Porta (interface)
public interface EnderecoRepository {
    Endereco save(Endereco endereco);
    Optional<Endereco> findById(String id);
}

// Adapter (implementação)
@Component
public class EnderecoRepositoryAdapter implements EnderecoRepository {
    // Implementação usando MongoDB
}
```

### **2. Value Object Pattern**
```java
@Getter
@EqualsAndHashCode
public class Cep {
    private final String valor;
    
    private Cep(String valor) {
        this.valor = valor;
    }
    
    public static Cep of(String cep) {
        // Validação e criação
    }
}
```

### **3. Use Case Pattern**
```java
@Service
public class ProcessarCepsUseCaseImpl implements ProcessarCepsUseCase {
    
    @Override
    public ResultadoProcessamento processar(List<String> ceps) {
        // Lógica de negócio isolada
    }
}
```

### **4. Mapper Pattern**
```java
@Component
public class EnderecoMapper {
    public EnderecoEntity toEntity(Endereco domain) { }
    public Endereco toDomain(EnderecoEntity entity) { }
}
```

## 📊 Benefícios da Arquitetura

### **Testabilidade**
- Domínio testável sem frameworks
- Mocks fáceis de criar (interfaces)
- Testes unitários isolados

### **Manutenibilidade**
- Código organizado e limpo
- Responsabilidades bem definidas
- Fácil de entender e modificar

### **Flexibilidade**
- Troca de tecnologias sem impacto no domínio
- Múltiplos adapters para a mesma porta
- Evolução independente das camadas

### **Escalabilidade**
- Processamento assíncrono via Kafka
- Separação de responsabilidades
- Fácil adicionar novos casos de uso

## 🚀 Endpoints da API

### **Processar CEPs (Assíncrono)**
```http
POST /api/enderecos/processar-ceps
Content-Type: application/json

{
  "ceps": ["01310100", "20040020", "30130100"]
}
```

### **CRUD de Endereços**
```http
POST   /api/enderecos           # Criar
GET    /api/enderecos/{id}      # Buscar por ID
GET    /api/enderecos/cep/{cep} # Buscar por CEP
GET    /api/enderecos           # Listar todos
PUT    /api/enderecos/{id}      # Atualizar
DELETE /api/enderecos/{id}      # Deletar
```

## 🎯 Próximos Passos

1. ✅ Arquitetura hexagonal implementada
2. ✅ Clean code aplicado
3. ✅ Design patterns utilizados
4. ⏳ Adicionar testes unitários
5. ⏳ Adicionar testes de integração
6. ⏳ Adicionar validações com Bean Validation
7. ⏳ Adicionar tratamento de exceções global
8. ⏳ Adicionar cache (Redis)
9. ⏳ Adicionar observabilidade (métricas, traces)

---

**Arquitetura limpa, testável e escalável! 🚀**

