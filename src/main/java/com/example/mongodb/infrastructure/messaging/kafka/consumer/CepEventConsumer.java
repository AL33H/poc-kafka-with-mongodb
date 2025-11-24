package com.example.mongodb.infrastructure.messaging.kafka.consumer;

import com.example.mongodb.application.service.ProcessarCepService;
import com.example.mongodb.infrastructure.messaging.kafka.event.CepEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Consumer Kafka para processar CEPs
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class CepEventConsumer {
    
    private final ProcessarCepService processarCepService;
    
    @KafkaListener(topics = "endereco.cep.process", groupId = "endereco-consumer-group")
    public void consumir(CepEvent event) {
        log.info("========================================");
        log.info("📥 CEP RECEBIDO PARA PROCESSAMENTO");
        log.info("========================================");
        log.info("🔹 CEP: {}", event.getCep());
        log.info("🔹 Timestamp: {}", event.getTimestamp());
        log.info("========================================");
        
        try {
            processarCepService.processar(event.getCep());
            
            log.info("✅ CEP processado com sucesso!");
            log.info("========================================");
        } catch (Exception e) {
            log.error("❌ Erro ao processar CEP {}: {}", event.getCep(), e.getMessage(), e);
            log.info("========================================");
        }
    }
}

