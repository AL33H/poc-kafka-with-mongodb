package com.example.mongodb.domain.port.output;

import com.example.mongodb.domain.model.Endereco;

/**
 * Porta de saída para publicação de eventos
 */
public interface EventPublisher {
    
    void publishCepParaProcessamento(String cep);
    
    void publishEnderecoCriado(Endereco endereco);
    
    void publishEnderecoAtualizado(Endereco endereco);
    
    void publishEnderecoDeletado(String id, String cep);
}

