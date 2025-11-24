import http from 'k6/http';
import { check, sleep } from 'k6';
import { Rate } from 'k6/metrics';

// Metricas customizadas
const errorRate = new Rate('errors');

// Configuracao do teste
export const options = {
    stages: [
        { duration: '1m', target: 100 },  // Ramp-up: 0 -> 10 usuarios em 30s
        { duration: '1m', target: 100 },  // Ramp-up: 0 -> 10 usuarios em 30s
        { duration: '1m', target: 200 },  // Ramp-up: 0 -> 10 usuarios em 30s
        { duration: '1m', target: 200 },   // Manutencao: 10 usuarios por 1min

    ],
    thresholds: {
        http_req_duration: ['p(95)<500'], // 95% das requisicoes devem ser < 500ms
        http_req_failed: ['rate<0.01'],   // Taxa de erro deve ser < 1%
        errors: ['rate<0.1'],              // Taxa de erro customizada < 10%
    },
};

const BASE_URL = 'http://localhost:8080/api/enderecos';

export default function () {
    // Teste 1: Listar todos os enderecos (GET)
    let response = http.get(BASE_URL);

    let checkResult = check(response, {
        'status is 200': (r) => r.status === 200,
        'response time < 500ms': (r) => r.timings.duration < 500,
        'response is array': (r) => Array.isArray(JSON.parse(r.body)),
    });

    errorRate.add(!checkResult);

    sleep(1); // Pausa de 1 segundo entre requisicoes
}

