package com.example.mongodb.infrastructure.persistence.mapper;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.infrastructure.persistence.entity.EnderecoEntity;
import org.springframework.stereotype.Component;

/**
 * Mapper entre entidade de domínio e entidade de persistência
 */
@Component
public class EnderecoMapper {
    
    public EnderecoEntity toEntity(Endereco domain) {
        if (domain == null) {
            return null;
        }
        
        return EnderecoEntity.builder()
            .id(domain.getId())
            .cep(domain.getCep())
            .logradouro(domain.getLogradouro())
            .complemento(domain.getComplemento())
            .bairro(domain.getBairro())
            .localidade(domain.getLocalidade())
            .uf(domain.getUf())
            .estado(domain.getEstado())
            .regiao(domain.getRegiao())
            .ibge(domain.getIbge())
            .gia(domain.getGia())
            .ddd(domain.getDdd())
            .siafi(domain.getSiafi())
            .build();
    }
    
    public Endereco toDomain(EnderecoEntity entity) {
        if (entity == null) {
            return null;
        }
        
        return Endereco.builder()
            .id(entity.getId())
            .cep(entity.getCep())
            .logradouro(entity.getLogradouro())
            .complemento(entity.getComplemento())
            .bairro(entity.getBairro())
            .localidade(entity.getLocalidade())
            .uf(entity.getUf())
            .estado(entity.getEstado())
            .regiao(entity.getRegiao())
            .ibge(entity.getIbge())
            .gia(entity.getGia())
            .ddd(entity.getDdd())
            .siafi(entity.getSiafi())
            .build();
    }
}

