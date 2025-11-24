package com.example.mongodb.presentation.mapper;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.domain.port.input.ProcessarCepsUseCase;
import com.example.mongodb.presentation.dto.request.EnderecoRequest;
import com.example.mongodb.presentation.dto.response.CepProcessamentoResponse;
import com.example.mongodb.presentation.dto.response.EnderecoResponse;
import org.springframework.stereotype.Component;

/**
 * Mapper entre DTOs de apresentação e modelo de domínio
 */
@Component
public class EnderecoControllerMapper {
    
    public Endereco toDomain(EnderecoRequest request) {
        if (request == null) {
            return null;
        }
        
        return Endereco.builder()
            .cep(request.getCep())
            .logradouro(request.getLogradouro())
            .complemento(request.getComplemento())
            .bairro(request.getBairro())
            .localidade(request.getLocalidade())
            .uf(request.getUf())
            .estado(request.getEstado())
            .regiao(request.getRegiao())
            .ibge(request.getIbge())
            .gia(request.getGia())
            .ddd(request.getDdd())
            .siafi(request.getSiafi())
            .build();
    }
    
    public EnderecoResponse toResponse(Endereco domain) {
        if (domain == null) {
            return null;
        }
        
        return EnderecoResponse.builder()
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
    
    public CepProcessamentoResponse toResponse(ProcessarCepsUseCase.ResultadoProcessamento resultado) {
        if (resultado == null) {
            return null;
        }
        
        return CepProcessamentoResponse.builder()
            .totalRecebidos(resultado.totalRecebidos())
            .jaExistentes(resultado.jaExistentes())
            .enviadosParaFila(resultado.enviadosParaFila())
            .cepsExistentes(resultado.cepsExistentes())
            .cepsEnviados(resultado.cepsEnviados())
            .build();
    }
}

