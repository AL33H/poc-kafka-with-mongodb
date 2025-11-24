package com.example.mongodb.domain.port.input;

import java.util.List;

/**
 * Porta de entrada para processar lista de CEPs
 */
public interface ProcessarCepsUseCase {
    
    ResultadoProcessamento processar(List<String> ceps);
    
    record ResultadoProcessamento(
        int totalRecebidos,
        int jaExistentes,
        int enviadosParaFila,
        List<String> cepsExistentes,
        List<String> cepsEnviados
    ) {}
}

