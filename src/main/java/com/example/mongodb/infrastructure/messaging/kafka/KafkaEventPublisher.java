package com.example.mongodb.infrastructure.messaging.kafka;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.domain.port.output.EventPublisher;
import com.example.mongodb.infrastructure.messaging.kafka.event.CepEvent;
import com.example.mongodb.infrastructure.messaging.kafka.event.EnderecoEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Adapter para publicação de eventos no Kafka
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class KafkaEventPublisher implements EventPublisher {
    
    private final KafkaTemplate<String, Object> kafkaTemplate;
    
    @Override
    public void publishCepParaProcessamento(String cep) {
        CepEvent event = new CepEvent(cep, LocalDateTime.now());
        
        log.info("Publicando CEP {} para processamento", cep);
        kafkaTemplate.send("endereco.cep.process", cep, event);
    }
    
    @Override
    public void publishEnderecoCriado(Endereco endereco) {
        EnderecoEvent event = new EnderecoEvent("ENDERECO_CRIADO", LocalDateTime.now(), endereco);
        
        log.info("Publicando evento de endereço criado. ID: {}", endereco.getId());
        kafkaTemplate.send("endereco.created", endereco.getId(), event);
    }
    
    @Override
    public void publishEnderecoAtualizado(Endereco endereco) {
        EnderecoEvent event = new EnderecoEvent("ENDERECO_ATUALIZADO", LocalDateTime.now(), endereco);
        
        log.info("Publicando evento de endereço atualizado. ID: {}", endereco.getId());
        kafkaTemplate.send("endereco.updated", endereco.getId(), event);
    }
    
    @Override
    public void publishEnderecoDeletado(String id, String cep) {
        Endereco endereco = Endereco.builder().id(id).cep(cep).build();
        EnderecoEvent event = new EnderecoEvent("ENDERECO_DELETADO", LocalDateTime.now(), endereco);
        
        log.info("Publicando evento de endereço deletado. ID: {}", id);
        kafkaTemplate.send("endereco.deleted", id, event);
    }
}

