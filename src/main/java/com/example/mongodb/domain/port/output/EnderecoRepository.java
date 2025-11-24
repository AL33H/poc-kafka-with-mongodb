package com.example.mongodb.domain.port.output;

import com.example.mongodb.domain.model.Endereco;

import java.util.List;
import java.util.Optional;

/**
 * Porta de saída para persistência de endereços
 */
public interface EnderecoRepository {
    
    Endereco save(Endereco endereco);
    
    Optional<Endereco> findById(String id);
    
    Optional<Endereco> findByCep(String cep);
    
    List<Endereco> findAll();
    
    void deleteById(String id);
    
    boolean existsByCep(String cep);
}

