package com.example.mongodb.application.service;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.domain.port.output.CepApiClient;
import com.example.mongodb.domain.port.output.EnderecoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Serviço para processar CEP buscando dados na API externa e salvando no banco
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProcessarCepService {
    
    private final CepApiClient cepApiClient;
    private final EnderecoRepository enderecoRepository;
    
    public void processar(String cep) {
        log.info("Processando CEP: {}", cep);
        
        // Verifica duplicação (pode ter sido criado entre a verificação inicial e agora)
        if (enderecoRepository.existsByCep(cep)) {
            log.warn("CEP {} já foi cadastrado. Ignorando.", cep);
            return;
        }
        
        // Busca dados na API externa
        cepApiClient.buscarPorCep(cep)
            .ifPresentOrElse(
                endereco -> {
                    Endereco enderecoSalvo = enderecoRepository.save(endereco);
                    log.info("Endereço salvo com sucesso. ID: {}, CEP: {}", 
                            enderecoSalvo.getId(), enderecoSalvo.getCep());
                },
                () -> log.warn("CEP {} não encontrado na API externa", cep)
            );
    }
}

