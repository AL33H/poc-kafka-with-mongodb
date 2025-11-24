package com.example.mongodb.application.usecase;

import com.example.mongodb.domain.port.input.ProcessarCepsUseCase;
import com.example.mongodb.domain.port.output.EnderecoRepository;
import com.example.mongodb.domain.port.output.EventPublisher;
import com.example.mongodb.domain.valueobject.Cep;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementação do caso de uso de processamento de CEPs
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProcessarCepsUseCaseImpl implements ProcessarCepsUseCase {
    
    private final EnderecoRepository enderecoRepository;
    private final EventPublisher eventPublisher;
    
    @Override
    public ResultadoProcessamento processar(List<String> ceps) {
        log.info("Iniciando processamento de {} CEPs", ceps.size());
        
        List<String> cepsExistentes = new ArrayList<>();
        List<String> cepsEnviados = new ArrayList<>();
        
        for (String cepStr : ceps) {
            try {
                Cep cep = Cep.of(cepStr);
                String cepValor = cep.getValor();
                
                if (enderecoRepository.existsByCep(cepValor)) {
                    log.debug("CEP {} já existe no banco", cepValor);
                    cepsExistentes.add(cepValor);
                } else {
                    log.debug("Enviando CEP {} para processamento assíncrono", cepValor);
                    eventPublisher.publishCepParaProcessamento(cepValor);
                    cepsEnviados.add(cepValor);
                }
            } catch (IllegalArgumentException e) {
                log.warn("CEP inválido ignorado: {} - {}", cepStr, e.getMessage());
            }
        }
        
        log.info("Processamento concluído: {} existentes, {} enviados", 
                cepsExistentes.size(), cepsEnviados.size());
        
        return new ResultadoProcessamento(
            ceps.size(),
            cepsExistentes.size(),
            cepsEnviados.size(),
            cepsExistentes,
            cepsEnviados
        );
    }
}

