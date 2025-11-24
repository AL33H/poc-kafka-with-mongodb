package com.example.mongodb.presentation.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO de resposta para processamento de CEPs
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CepProcessamentoResponse {
    private int totalRecebidos;
    private int jaExistentes;
    private int enviadosParaFila;
    private List<String> cepsExistentes;
    private List<String> cepsEnviados;
}

