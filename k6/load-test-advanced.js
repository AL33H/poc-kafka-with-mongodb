import http from 'k6/http';
import { check, sleep, group } from 'k6';
import { Rate, Trend, Counter } from 'k6/metrics';
import { randomItem, randomIntBetween } from 'https://jslib.k6.io/k6-utils/1.2.0/index.js';

// Metricas customizadas
const errorRate = new Rate('errors');
const getEnderecoTrend = new Trend('get_endereco_duration');
const postEnderecoTrend = new Trend('post_endereco_duration');
const putEnderecoTrend = new Trend('put_endereco_duration');
const deleteEnderecoTrend = new Trend('delete_endereco_duration');
const totalRequests = new Counter('total_requests');

// Configuracao do teste
export const options = {
    scenarios: {
        // Cenario 1: Leitura constante (70% do trafego)
        read_heavy: {
            executor: 'ramping-vus',
            startVUs: 0,
            stages: [
                { duration: '1m', target: 20 },
                { duration: '3m', target: 20 },
                { duration: '1m', target: 0 },
            ],
            gracefulRampDown: '30s',
            exec: 'readScenario',
        },
        // Cenario 2: Escrita moderada (20% do trafego)
        write_moderate: {
            executor: 'ramping-vus',
            startVUs: 0,
            stages: [
                { duration: '1m', target: 5 },
                { duration: '3m', target: 5 },
                { duration: '1m', target: 0 },
            ],
            gracefulRampDown: '30s',
            exec: 'writeScenario',
        },
        // Cenario 3: Teste de pico (10% do trafego)
        spike_test: {
            executor: 'ramping-vus',
            startVUs: 0,
            stages: [
                { duration: '30s', target: 0 },
                { duration: '10s', target: 50 },  // Pico rapido
                { duration: '30s', target: 50 },
                { duration: '10s', target: 0 },
            ],
            gracefulRampDown: '10s',
            exec: 'spikeScenario',
        },
    },
    thresholds: {
        http_req_duration: ['p(95)<1000', 'p(99)<2000'],
        http_req_failed: ['rate<0.05'],
        errors: ['rate<0.1'],
        'get_endereco_duration': ['p(95)<500'],
        'post_endereco_duration': ['p(95)<1000'],
        'put_endereco_duration': ['p(95)<1000'],
        'delete_endereco_duration': ['p(95)<500'],
    },
};

const BASE_URL = 'http://localhost:8080/api/enderecos';
const headers = { 'Content-Type': 'application/json' };

// Dados de exemplo para testes
const enderecosSample = [
    {
        cep: '01310-100',
        logradouro: 'Avenida Paulista',
        complemento: 'Apto 101',
        unidade: '',
        bairro: 'Bela Vista',
        localidade: 'São Paulo',
        uf: 'SP',
        estado: 'São Paulo',
        regiao: 'Sudeste',
        ibge: '3550308',
        gia: '1004',
        ddd: '11',
        siafi: '7107'
    },
    {
        cep: '20040-020',
        logradouro: 'Avenida Rio Branco',
        complemento: 'Sala 501',
        unidade: '',
        bairro: 'Centro',
        localidade: 'Rio de Janeiro',
        uf: 'RJ',
        estado: 'Rio de Janeiro',
        regiao: 'Sudeste',
        ibge: '3304557',
        gia: '',
        ddd: '21',
        siafi: '6001'
    },
    {
        cep: '40020-000',
        logradouro: 'Praça da Sé',
        complemento: '',
        unidade: '',
        bairro: 'Centro',
        localidade: 'Salvador',
        uf: 'BA',
        estado: 'Bahia',
        regiao: 'Nordeste',
        ibge: '2927408',
        gia: '',
        ddd: '71',
        siafi: '3849'
    },
    {
        cep: '30130-010',
        logradouro: 'Avenida Afonso Pena',
        complemento: 'Loja 10',
        unidade: '',
        bairro: 'Centro',
        localidade: 'Belo Horizonte',
        uf: 'MG',
        estado: 'Minas Gerais',
        regiao: 'Sudeste',
        ibge: '3106200',
        gia: '',
        ddd: '31',
        siafi: '4123'
    },
    {
        cep: '80010-000',
        logradouro: 'Rua XV de Novembro',
        complemento: '',
        unidade: '',
        bairro: 'Centro',
        localidade: 'Curitiba',
        uf: 'PR',
        estado: 'Paraná',
        regiao: 'Sul',
        ibge: '4106902',
        gia: '',
        ddd: '41',
        siafi: '7535'
    }
];

// Cenario 1: Operacoes de leitura
export function readScenario() {
    group('Read Operations', function () {
        totalRequests.add(1);
        
        // GET: Listar todos
        let response = http.get(BASE_URL);
        getEnderecoTrend.add(response.timings.duration);
        
        let checkResult = check(response, {
            'GET all - status 200': (r) => r.status === 200,
            'GET all - response time OK': (r) => r.timings.duration < 1000,
            'GET all - is array': (r) => Array.isArray(JSON.parse(r.body)),
        });
        
        errorRate.add(!checkResult);
        
        // Se houver enderecos, buscar um por CEP
        if (response.status === 200) {
            const enderecos = JSON.parse(response.body);
            if (enderecos.length > 0) {
                const randomEndereco = randomItem(enderecos);
                if (randomEndereco.cep) {
                    sleep(0.5);
                    
                    let cepResponse = http.get(`${BASE_URL}/cep/${randomEndereco.cep}`);
                    getEnderecoTrend.add(cepResponse.timings.duration);
                    
                    check(cepResponse, {
                        'GET by CEP - status 200': (r) => r.status === 200,
                        'GET by CEP - response time OK': (r) => r.timings.duration < 500,
                    });
                }
            }
        }
    });
    
    sleep(randomIntBetween(1, 3));
}

// Cenario 2: Operacoes de escrita
export function writeScenario() {
    group('Write Operations', function () {
        totalRequests.add(1);
        
        // POST: Criar novo endereco
        const novoEndereco = randomItem(enderecosSample);
        novoEndereco.cep = `${randomIntBetween(10000, 99999)}-${randomIntBetween(100, 999)}`;
        
        let postResponse = http.post(BASE_URL, JSON.stringify(novoEndereco), { headers });
        postEnderecoTrend.add(postResponse.timings.duration);
        
        let postCheck = check(postResponse, {
            'POST - status 201': (r) => r.status === 201,
            'POST - response time OK': (r) => r.timings.duration < 1000,
            'POST - has id': (r) => JSON.parse(r.body).id !== undefined,
        });
        
        errorRate.add(!postCheck);
        
        // Se criou com sucesso, atualizar e depois deletar
        if (postResponse.status === 201) {
            const createdEndereco = JSON.parse(postResponse.body);
            const enderecoId = createdEndereco.id;
            
            sleep(1);
            
            // PUT: Atualizar
            createdEndereco.complemento = `Apto ${randomIntBetween(100, 999)}`;
            let putResponse = http.put(`${BASE_URL}/${enderecoId}`, JSON.stringify(createdEndereco), { headers });
            putEnderecoTrend.add(putResponse.timings.duration);
            
            check(putResponse, {
                'PUT - status 200': (r) => r.status === 200,
                'PUT - response time OK': (r) => r.timings.duration < 1000,
            });
            
            sleep(1);
            
            // DELETE: Remover
            let deleteResponse = http.del(`${BASE_URL}/${enderecoId}`);
            deleteEnderecoTrend.add(deleteResponse.timings.duration);
            
            check(deleteResponse, {
                'DELETE - status 204': (r) => r.status === 204,
                'DELETE - response time OK': (r) => r.timings.duration < 500,
            });
        }
    });
    
    sleep(randomIntBetween(2, 5));
}

// Cenario 3: Teste de pico (apenas leitura rapida)
export function spikeScenario() {
    totalRequests.add(1);
    
    let response = http.get(BASE_URL);
    
    check(response, {
        'Spike - status 200': (r) => r.status === 200,
        'Spike - response time under load': (r) => r.timings.duration < 2000,
    });
    
    sleep(0.1); // Pausa minima para simular pico
}

// Funcao executada no final do teste
export function handleSummary(data) {
    return {
        'k6/summary.json': JSON.stringify(data),
        stdout: textSummary(data, { indent: ' ', enableColors: true }),
    };
}

function textSummary(data, options) {
    const indent = options.indent || '';
    const enableColors = options.enableColors || false;
    
    let summary = '\n';
    summary += `${indent}========== RESUMO DO TESTE DE CARGA ==========\n\n`;
    summary += `${indent}Total de requisicoes: ${data.metrics.total_requests.values.count}\n`;
    summary += `${indent}Taxa de erro: ${(data.metrics.errors.values.rate * 100).toFixed(2)}%\n`;
    summary += `${indent}Requisicoes falhadas: ${(data.metrics.http_req_failed.values.rate * 100).toFixed(2)}%\n\n`;
    
    summary += `${indent}Tempos de resposta:\n`;
    summary += `${indent}  - Média: ${data.metrics.http_req_duration.values.avg.toFixed(2)}ms\n`;
    summary += `${indent}  - Mediana: ${data.metrics.http_req_duration.values.med.toFixed(2)}ms\n`;
    summary += `${indent}  - P95: ${data.metrics.http_req_duration.values['p(95)'].toFixed(2)}ms\n`;
    summary += `${indent}  - P99: ${data.metrics.http_req_duration.values['p(99)'].toFixed(2)}ms\n`;
    summary += `${indent}  - Máximo: ${data.metrics.http_req_duration.values.max.toFixed(2)}ms\n\n`;
    
    summary += `${indent}==============================================\n`;
    
    return summary;
}

