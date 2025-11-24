package com.example.mongodb.domain.valueobject;

import lombok.EqualsAndHashCode;
import lombok.Getter;

/**
 * Value Object representando um CEP brasileiro
 */
@Getter
@EqualsAndHashCode
public class Cep {
    
    private final String valor;
    
    private Cep(String valor) {
        this.valor = valor;
    }
    
    public static Cep of(String cep) {
        if (cep == null || cep.isEmpty()) {
            throw new IllegalArgumentException("CEP não pode ser nulo ou vazio");
        }
        
        String cepLimpo = cep.replaceAll("[^0-9]", "");
        
        if (cepLimpo.length() != 8) {
            throw new IllegalArgumentException("CEP deve conter 8 dígitos");
        }
        
        return new Cep(cepLimpo);
    }
    
    public String getFormatado() {
        return valor.substring(0, 5) + "-" + valor.substring(5);
    }
    
    @Override
    public String toString() {
        return valor;
    }
}

