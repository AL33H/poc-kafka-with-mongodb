package com.example.mongodb.application.usecase;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.domain.port.input.GerenciarEnderecoUseCase;
import com.example.mongodb.domain.port.output.EnderecoRepository;
import com.example.mongodb.domain.port.output.EventPublisher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Implementação do caso de uso de gerenciamento de endereços
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class GerenciarEnderecoUseCaseImpl implements GerenciarEnderecoUseCase {
    
    private final EnderecoRepository enderecoRepository;
    private final EventPublisher eventPublisher;
    
    @Override
    public Endereco criar(Endereco endereco) {
        log.info("Criando novo endereço com CEP: {}", endereco.getCep());
        
        if (!endereco.isValid()) {
            throw new IllegalArgumentException("Endereço inválido");
        }
        
        Endereco enderecoSalvo = enderecoRepository.save(endereco);
        eventPublisher.publishEnderecoCriado(enderecoSalvo);
        
        log.info("Endereço criado com sucesso. ID: {}", enderecoSalvo.getId());
        return enderecoSalvo;
    }
    
    @Override
    public Optional<Endereco> buscarPorId(String id) {
        log.debug("Buscando endereço por ID: {}", id);
        return enderecoRepository.findById(id);
    }
    
    @Override
    public Optional<Endereco> buscarPorCep(String cep) {
        log.debug("Buscando endereço por CEP: {}", cep);
        return enderecoRepository.findByCep(cep);
    }
    
    @Override
    public List<Endereco> listarTodos() {
        log.debug("Listando todos os endereços");
        return enderecoRepository.findAll();
    }
    
    @Override
    public Optional<Endereco> atualizar(String id, Endereco endereco) {
        log.info("Atualizando endereço ID: {}", id);
        
        return enderecoRepository.findById(id)
            .map(enderecoExistente -> {
                endereco.setId(id);
                Endereco enderecoAtualizado = enderecoRepository.save(endereco);
                eventPublisher.publishEnderecoAtualizado(enderecoAtualizado);
                
                log.info("Endereço atualizado com sucesso. ID: {}", id);
                return enderecoAtualizado;
            });
    }
    
    @Override
    public boolean deletar(String id) {
        log.info("Deletando endereço ID: {}", id);
        
        return enderecoRepository.findById(id)
            .map(endereco -> {
                enderecoRepository.deleteById(id);
                eventPublisher.publishEnderecoDeletado(id, endereco.getCep());
                
                log.info("Endereço deletado com sucesso. ID: {}", id);
                return true;
            })
            .orElse(false);
    }
}

