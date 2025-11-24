# 📊 Guia de Testes de Carga com K6

## 🎯 O que é K6?

K6 é uma ferramenta moderna de teste de carga open-source que permite:
- Testar performance de APIs
- Simular múltiplos usuários simultâneos
- Identificar gargalos de performance
- Validar SLAs (Service Level Agreements)
- Gerar relatórios detalhados

## 📦 Instalação

### Windows

#### Opção 1: Chocolatey
```bash
choco install k6
```

#### Opção 2: Winget
```bash
winget install k6
```

#### Opção 3: Download Manual
1. Acesse: https://github.com/grafana/k6/releases
2. Baixe o arquivo `.msi` para Windows
3. Execute o instalador

### Linux (Ubuntu/Debian)
```bash
sudo gpg -k
sudo gpg --no-default-keyring --keyring /usr/share/keyrings/k6-archive-keyring.gpg --keyserver hkp://keyserver.ubuntu.com:80 --recv-keys C5AD17C747E3415A3642D57D77C6C491D6AC1D69
echo "deb [signed-by=/usr/share/keyrings/k6-archive-keyring.gpg] https://dl.k6.io/deb stable main" | sudo tee /etc/apt/sources.list.d/k6.list
sudo apt-get update
sudo apt-get install k6
```

### macOS
```bash
brew install k6
```

### Verificar Instalação
```bash
k6 version
```

## 📁 Estrutura dos Testes

### Arquivos Criados

```
k6/
├── load-test-basic.js       # Teste básico de carga
├── load-test-advanced.js    # Teste avançado com múltiplos cenários
├── stress-test.js           # Teste de stress para encontrar limites
├── run-tests.bat            # Script para executar testes (Windows)
├── run-tests.sh             # Script para executar testes (Linux/Mac)
└── K6-GUIDE.md             # Este guia
```

## 🚀 Como Executar

### Método 1: Script Interativo (Recomendado)

#### Windows
```bash
cd k6
run-tests.bat
```

#### Linux/Mac
```bash
cd k6
chmod +x run-tests.sh
./run-tests.sh
```

### Método 2: Linha de Comando

#### Teste Básico
```bash
cd k6
k6 run load-test-basic.js
```

#### Teste Avançado
```bash
cd k6
k6 run load-test-advanced.js
```

#### Teste de Stress
```bash
cd k6
k6 run stress-test.js
```

#### Teste Rápido (30 segundos)
```bash
cd k6
k6 run --duration 30s --vus 10 load-test-basic.js
```

## 📊 Tipos de Testes

### 1. Teste Básico (`load-test-basic.js`)

**Duração**: ~3 minutos

**Cenário**:
- 0 → 10 usuários em 30s (ramp-up)
- 10 usuários por 1 minuto (manutenção)
- 10 → 50 usuários em 30s (pico)
- 50 usuários por 1 minuto (manutenção)
- 50 → 0 usuários em 30s (ramp-down)

**Objetivo**: Teste básico de carga para validar comportamento geral da API

**Thresholds**:
- 95% das requisições < 500ms
- Taxa de erro < 1%

### 2. Teste Avançado (`load-test-advanced.js`)

**Duração**: ~5 minutos

**Cenários**:

1. **Read Heavy (70% do tráfego)**
   - Operações de leitura (GET)
   - 20 usuários simultâneos
   - Simula consultas constantes

2. **Write Moderate (20% do tráfego)**
   - Operações de escrita (POST, PUT, DELETE)
   - 5 usuários simultâneos
   - Simula operações CRUD completas

3. **Spike Test (10% do tráfego)**
   - Pico rápido de 50 usuários
   - Testa resiliência sob carga súbita

**Objetivo**: Simular cenário realista com múltiplos tipos de operações

**Thresholds**:
- P95 < 1000ms
- P99 < 2000ms
- Taxa de erro < 5%

### 3. Teste de Stress (`stress-test.js`)

**Duração**: ~30 minutos

**Cenário**:
- Aumenta gradualmente de 50 → 300 usuários
- Mantém cada nível por 5 minutos
- Identifica ponto de quebra do sistema

**Objetivo**: Encontrar limites de capacidade da aplicação

**Thresholds**:
- P95 < 2000ms
- P99 < 5000ms
- Taxa de erro < 10%

## 📈 Entendendo os Resultados

### Métricas Principais

#### http_req_duration
Tempo de resposta das requisições
- **avg**: Tempo médio
- **med**: Mediana (50% das requisições)
- **p(95)**: 95% das requisições abaixo deste valor
- **p(99)**: 99% das requisições abaixo deste valor
- **max**: Tempo máximo

#### http_req_failed
Taxa de requisições falhadas (status 4xx, 5xx)

#### http_reqs
Total de requisições realizadas

#### vus (Virtual Users)
Número de usuários virtuais simultâneos

#### iterations
Número de vezes que o script foi executado

### Exemplo de Saída

```
     ✓ status is 200
     ✓ response time < 500ms
     ✓ response is array

     checks.........................: 100.00% ✓ 1500      ✗ 0
     data_received..................: 2.1 MB  70 kB/s
     data_sent......................: 150 kB  5.0 kB/s
     http_req_blocked...............: avg=1.2ms    min=0s      med=0s      max=50ms    p(95)=5ms
     http_req_duration..............: avg=120ms    min=50ms    med=100ms   max=500ms   p(95)=250ms
     http_req_failed................: 0.00%   ✓ 0         ✗ 1500
     http_reqs......................: 1500    50/s
     iterations.....................: 1500    50/s
     vus............................: 10      min=10      max=50
```

### Interpretação

✅ **Bom**:
- P95 < 500ms
- Taxa de erro < 1%
- Checks passando 100%

⚠️ **Atenção**:
- P95 entre 500ms - 1000ms
- Taxa de erro entre 1% - 5%
- Alguns checks falhando

❌ **Crítico**:
- P95 > 1000ms
- Taxa de erro > 5%
- Muitos checks falhando

## 🎯 Thresholds (Limites)

Thresholds definem critérios de sucesso/falha do teste.

### Exemplos

```javascript
thresholds: {
    // 95% das requisições devem ser < 500ms
    'http_req_duration': ['p(95)<500'],
    
    // Taxa de erro deve ser < 1%
    'http_req_failed': ['rate<0.01'],
    
    // Pelo menos 95% dos checks devem passar
    'checks': ['rate>0.95'],
}
```

## 🔧 Personalizando Testes

### Alterar Número de Usuários

```javascript
export const options = {
    vus: 20,              // 20 usuários simultâneos
    duration: '5m',       // Por 5 minutos
};
```

### Alterar Stages (Fases)

```javascript
export const options = {
    stages: [
        { duration: '1m', target: 10 },   // Subir para 10
        { duration: '3m', target: 10 },   // Manter em 10
        { duration: '1m', target: 0 },    // Descer para 0
    ],
};
```

### Adicionar Checks Customizados

```javascript
check(response, {
    'status is 200': (r) => r.status === 200,
    'response has data': (r) => r.body.length > 0,
    'response time OK': (r) => r.timings.duration < 500,
});
```

## 📊 Exportando Resultados

### JSON
```bash
k6 run --out json=results.json load-test-basic.js
```

### CSV
```bash
k6 run --out csv=results.csv load-test-basic.js
```

### InfluxDB + Grafana
```bash
k6 run --out influxdb=http://localhost:8086/k6 load-test-basic.js
```

## 🎯 Boas Práticas

### 1. Sempre Teste em Ambiente Controlado
- Não execute testes de carga em produção
- Use ambiente de staging/homologação

### 2. Comece Pequeno
- Inicie com poucos usuários
- Aumente gradualmente

### 3. Monitore o Sistema
- Observe CPU, memória, disco
- Monitore banco de dados
- Verifique logs de erro

### 4. Defina Objetivos Claros
- Quantos usuários simultâneos?
- Qual tempo de resposta aceitável?
- Qual taxa de erro tolerável?

### 5. Execute Múltiplas Vezes
- Um teste não é suficiente
- Execute várias vezes para validar resultados
- Compare resultados entre execuções

## 🔍 Troubleshooting

### Erro: "k6: command not found"
**Solução**: K6 não está instalado ou não está no PATH
```bash
# Verificar instalação
k6 version

# Reinstalar se necessário
```

### Erro: "Connection refused"
**Solução**: API não está rodando
```bash
# Verificar se API está rodando
curl http://localhost:8080/actuator/health

# Iniciar API
cd ..
run.bat  # ou ./run.sh
```

### Erro: "Too many open files"
**Solução**: Limite de arquivos abertos (Linux/Mac)
```bash
# Aumentar limite temporariamente
ulimit -n 10000
```

### Alta Taxa de Erro
**Possíveis causas**:
- API não aguenta a carga
- Banco de dados sobrecarregado
- Timeout muito baixo
- Recursos insuficientes (CPU/RAM)

**Soluções**:
- Reduzir número de usuários
- Otimizar queries do banco
- Aumentar recursos do servidor
- Adicionar cache

## 📚 Recursos Adicionais

### Documentação Oficial
- https://k6.io/docs/

### Exemplos
- https://k6.io/docs/examples/

### Comunidade
- https://community.k6.io/

### Grafana Cloud K6
- https://grafana.com/products/cloud/k6/

## 🎓 Próximos Passos

1. **Execute o teste básico**
   ```bash
   cd k6
   k6 run load-test-basic.js
   ```

2. **Analise os resultados**
   - Verifique P95 e P99
   - Observe taxa de erro
   - Identifique gargalos

3. **Execute o teste avançado**
   ```bash
   k6 run load-test-advanced.js
   ```

4. **Otimize a aplicação**
   - Adicione índices no MongoDB
   - Implemente cache
   - Otimize queries

5. **Execute novamente e compare**
   - Valide melhorias
   - Documente resultados

## 💡 Dicas

1. **Sempre aqueça o sistema** antes de testes importantes
2. **Use ramp-up gradual** para evitar picos artificiais
3. **Monitore recursos** durante os testes
4. **Documente resultados** para comparações futuras
5. **Automatize testes** em CI/CD

## ✅ Checklist Pré-Teste

- [ ] API está rodando
- [ ] MongoDB está rodando
- [ ] K6 está instalado
- [ ] Ambiente de teste preparado
- [ ] Monitoramento configurado
- [ ] Objetivos definidos
- [ ] Thresholds configurados

## 🎉 Conclusão

Os testes de carga com K6 estão prontos para uso! Execute os scripts e valide a performance da sua API.

**Comando rápido para começar:**
```bash
cd k6
run-tests.bat  # Windows
./run-tests.sh # Linux/Mac
```

