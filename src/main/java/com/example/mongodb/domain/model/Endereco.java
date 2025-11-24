package com.example.mongodb.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Entidade de domínio representando um Endereço brasileiro
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Endereco {
    
    private String id;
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
    
    public boolean isValid() {
        return cep != null && !cep.isEmpty();
    }
    
    public String getCepFormatado() {
        if (cep == null || cep.length() != 8) {
            return cep;
        }
        return cep.substring(0, 5) + "-" + cep.substring(5);
    }
}

