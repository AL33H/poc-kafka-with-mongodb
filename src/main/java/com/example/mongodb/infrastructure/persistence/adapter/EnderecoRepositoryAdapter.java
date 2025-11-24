package com.example.mongodb.infrastructure.persistence.adapter;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.domain.port.output.EnderecoRepository;
import com.example.mongodb.infrastructure.persistence.entity.EnderecoEntity;
import com.example.mongodb.infrastructure.persistence.mapper.EnderecoMapper;
import com.example.mongodb.infrastructure.persistence.repository.EnderecoMongoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Adapter que implementa a porta de saída EnderecoRepository usando MongoDB
 */
@Component
@RequiredArgsConstructor
public class EnderecoRepositoryAdapter implements EnderecoRepository {
    
    private final EnderecoMongoRepository mongoRepository;
    private final EnderecoMapper mapper;
    
    @Override
    public Endereco save(Endereco endereco) {
        EnderecoEntity entity = mapper.toEntity(endereco);
        EnderecoEntity savedEntity = mongoRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }
    
    @Override
    public Optional<Endereco> findById(String id) {
        return mongoRepository.findById(id)
            .map(mapper::toDomain);
    }
    
    @Override
    public Optional<Endereco> findByCep(String cep) {
        return mongoRepository.findByCep(cep)
            .map(mapper::toDomain);
    }
    
    @Override
    public List<Endereco> findAll() {
        return mongoRepository.findAll().stream()
            .map(mapper::toDomain)
            .collect(Collectors.toList());
    }
    
    @Override
    public void deleteById(String id) {
        mongoRepository.deleteById(id);
    }
    
    @Override
    public boolean existsByCep(String cep) {
        return mongoRepository.existsByCep(cep);
    }
}

