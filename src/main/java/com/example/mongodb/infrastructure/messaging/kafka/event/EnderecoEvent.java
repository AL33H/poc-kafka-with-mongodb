package com.example.mongodb.infrastructure.messaging.kafka.event;

import com.example.mongodb.domain.model.Endereco;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Evento Kafka para operações de endereço
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnderecoEvent {
    private String eventType;
    private LocalDateTime timestamp;
    private Endereco data;
}

