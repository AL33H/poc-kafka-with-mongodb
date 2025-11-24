package com.example.mongodb.infrastructure.persistence.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Entidade MongoDB para persistência de endereços
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "enderecos")
public class EnderecoEntity {
    
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String cep;
    
    private String logradouro;
    private String complemento;
    private String bairro;
    private String localidade;
    private String uf;
    private String estado;
    private String regiao;
    private String ibge;
    private String gia;
    private String ddd;
    private String siafi;
}

