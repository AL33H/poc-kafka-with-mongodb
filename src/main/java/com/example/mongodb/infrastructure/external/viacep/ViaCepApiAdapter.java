package com.example.mongodb.infrastructure.external.viacep;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.domain.port.output.CepApiClient;
import com.example.mongodb.infrastructure.external.viacep.dto.ViaCepResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

/**
 * Adapter para integração com a API ViaCEP
 */
@Slf4j
@Component
public class ViaCepApiAdapter implements CepApiClient {
    
    private static final String VIA_CEP_URL = "https://viacep.com.br/ws/{cep}/json/";
    private final RestTemplate restTemplate;
    
    public ViaCepApiAdapter() {
        this.restTemplate = new RestTemplate();
    }
    
    @Override
    public Optional<Endereco> buscarPorCep(String cep) {
        try {
            log.info("Buscando CEP {} na API ViaCEP", cep);
            
            ViaCepResponse response = restTemplate.getForObject(
                VIA_CEP_URL, 
                ViaCepResponse.class, 
                cep
            );
            
            if (response == null || Boolean.TRUE.equals(response.getErro())) {
                log.warn("CEP {} não encontrado na API ViaCEP", cep);
                return Optional.empty();
            }
            
            Endereco endereco = Endereco.builder()
                .cep(response.getCep().replaceAll("[^0-9]", ""))
                .logradouro(response.getLogradouro())
                .complemento(response.getComplemento())
                .bairro(response.getBairro())
                .localidade(response.getLocalidade())
                .uf(response.getUf())
                .ibge(response.getIbge())
                .gia(response.getGia())
                .ddd(response.getDdd())
                .siafi(response.getSiafi())
                .build();
            
            log.info("CEP {} encontrado com sucesso", cep);
            return Optional.of(endereco);
            
        } catch (Exception e) {
            log.error("Erro ao buscar CEP {} na API ViaCEP: {}", cep, e.getMessage());
            return Optional.empty();
        }
    }
}

