# 📊 Testes de Carga com K6

Testes de performance e carga para a API de Endereços usando K6.

## 🚀 Quick Start

### 1. Instalar K6

#### Windows
```bash
choco install k6
# ou
winget install k6
```

#### Linux
```bash
sudo apt-get update
sudo apt-get install k6
```

#### macOS
```bash
brew install k6
```

### 2. Executar Testes

#### Método Fácil (Script Interativo)
```bash
# Windows
run-tests.bat

# Linux/Mac
chmod +x run-tests.sh
./run-tests.sh
```

#### Método Direto
```bash
# Teste básico
k6 run load-test-basic.js

# Teste avançado
k6 run load-test-advanced.js

# Teste de stress
k6 run stress-test.js
```

## 📁 Arquivos

| Arquivo | Descrição | Duração |
|---------|-----------|---------|
| `load-test-basic.js` | Teste básico de carga | ~3 min |
| `load-test-advanced.js` | Teste com múltiplos cenários | ~5 min |
| `stress-test.js` | Teste de stress progressivo | ~30 min |
| `run-tests.bat` | Script executor (Windows) | - |
| `run-tests.sh` | Script executor (Linux/Mac) | - |
| `K6-GUIDE.md` | Guia completo | - |

## 🎯 Tipos de Testes

### Teste Básico
- **Objetivo**: Validar comportamento geral
- **Usuários**: 10 → 50
- **Operações**: GET /api/enderecos
- **Threshold**: P95 < 500ms

### Teste Avançado
- **Objetivo**: Simular cenário realista
- **Cenários**: 3 (Read, Write, Spike)
- **Operações**: GET, POST, PUT, DELETE
- **Threshold**: P95 < 1000ms

### Teste de Stress
- **Objetivo**: Encontrar limites
- **Usuários**: 50 → 300
- **Duração**: 30 minutos
- **Threshold**: P95 < 2000ms

## 📊 Métricas Importantes

- **http_req_duration**: Tempo de resposta
- **http_req_failed**: Taxa de erro
- **http_reqs**: Total de requisições
- **vus**: Usuários virtuais simultâneos
- **checks**: Validações passando

## ✅ Pré-requisitos

1. **API rodando**: http://localhost:8080
2. **MongoDB rodando**: localhost:27017
3. **K6 instalado**: `k6 version`

## 🔍 Verificar API

```bash
curl http://localhost:8080/actuator/health
```

## 📈 Exemplo de Resultado

```
✓ status is 200
✓ response time < 500ms

checks.........................: 100.00% ✓ 1500  ✗ 0
http_req_duration..............: avg=120ms p(95)=250ms
http_req_failed................: 0.00%
http_reqs......................: 1500 (50/s)
```

## 🎓 Documentação

Para guia completo, consulte: **[K6-GUIDE.md](K6-GUIDE.md)**

## 💡 Dicas

1. Sempre execute em ambiente de teste
2. Comece com teste básico
3. Monitore recursos do sistema
4. Compare resultados entre execuções
5. Documente melhorias

## 🔗 Links Úteis

- [Documentação K6](https://k6.io/docs/)
- [Exemplos K6](https://k6.io/docs/examples/)
- [Comunidade K6](https://community.k6.io/)

---

**Pronto para testar? Execute: `run-tests.bat` ou `./run-tests.sh`** 🚀

