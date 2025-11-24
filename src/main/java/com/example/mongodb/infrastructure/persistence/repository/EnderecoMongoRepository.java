package com.example.mongodb.infrastructure.persistence.repository;

import com.example.mongodb.infrastructure.persistence.entity.EnderecoEntity;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repositório MongoDB para endereços
 */
@Repository
public interface EnderecoMongoRepository extends MongoRepository<EnderecoEntity, String> {
    
    Optional<EnderecoEntity> findByCep(String cep);
    
    boolean existsByCep(String cep);
}

