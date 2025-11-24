package com.example.mongodb.domain.port.output;

import com.example.mongodb.domain.model.Endereco;

import java.util.Optional;

/**
 * Porta de saída para buscar dados de CEP em API externa
 */
public interface CepApiClient {
    
    Optional<Endereco> buscarPorCep(String cep);
}

