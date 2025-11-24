package com.example.mongodb.infrastructure.messaging.kafka.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Evento Kafka para processamento de CEP
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CepEvent {
    private String cep;
    private LocalDateTime timestamp;
}

