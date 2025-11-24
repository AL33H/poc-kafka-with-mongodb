import http from 'k6/http';
import { check, sleep } from 'k6';
import { Rate, Trend } from 'k6/metrics';

// Metricas customizadas
const errorRate = new Rate('errors');
const requestDuration = new Trend('request_duration');

// Configuracao do teste de stress
export const options = {
    stages: [
        { duration: '2m', target: 50 },   // Ramp-up para 50 usuarios
        { duration: '5m', target: 50 },   // Manutencao em 50 usuarios
        { duration: '2m', target: 100 },  // Aumentar para 100 usuarios
        { duration: '5m', target: 100 },  // Manutencao em 100 usuarios
        { duration: '2m', target: 200 },  // Aumentar para 200 usuarios
        { duration: '5m', target: 200 },  // Manutencao em 200 usuarios
        { duration: '2m', target: 300 },  // Aumentar para 300 usuarios
        { duration: '5m', target: 300 },  // Manutencao em 300 usuarios
        { duration: '5m', target: 0 },    // Ramp-down gradual
    ],
    thresholds: {
        http_req_duration: ['p(95)<2000', 'p(99)<5000'],
        http_req_failed: ['rate<0.1'],
        errors: ['rate<0.2'],
    },
};

const BASE_URL = 'http://localhost:8080/api/enderecos';

export default function () {
    const response = http.get(BASE_URL);
    
    requestDuration.add(response.timings.duration);
    
    const checkResult = check(response, {
        'status is 200': (r) => r.status === 200,
        'response time acceptable': (r) => r.timings.duration < 5000,
    });
    
    errorRate.add(!checkResult);
    
    sleep(1);
}

export function handleSummary(data) {
    console.log('\n========== TESTE DE STRESS - RESULTADOS ==========');
    console.log(`Total de requisicoes: ${data.metrics.http_reqs.values.count}`);
    console.log(`Taxa de erro: ${(data.metrics.errors.values.rate * 100).toFixed(2)}%`);
    console.log(`Tempo medio: ${data.metrics.http_req_duration.values.avg.toFixed(2)}ms`);
    console.log(`P95: ${data.metrics.http_req_duration.values['p(95)'].toFixed(2)}ms`);
    console.log(`P99: ${data.metrics.http_req_duration.values['p(99)'].toFixed(2)}ms`);
    console.log(`Maximo: ${data.metrics.http_req_duration.values.max.toFixed(2)}ms`);
    console.log('==================================================\n');
    
    return {
        'k6/stress-test-summary.json': JSON.stringify(data),
    };
}

