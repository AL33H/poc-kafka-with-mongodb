package com.example.mongodb.domain.port.input;

import com.example.mongodb.domain.model.Endereco;

import java.util.List;
import java.util.Optional;

/**
 * Porta de entrada para gerenciar endereços
 */
public interface GerenciarEnderecoUseCase {
    
    Endereco criar(Endereco endereco);
    
    Optional<Endereco> buscarPorId(String id);
    
    Optional<Endereco> buscarPorCep(String cep);
    
    List<Endereco> listarTodos();
    
    Optional<Endereco> atualizar(String id, Endereco endereco);
    
    boolean deletar(String id);
}

