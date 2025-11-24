package com.example.mongodb.presentation.controller;

import com.example.mongodb.domain.model.Endereco;
import com.example.mongodb.domain.port.input.GerenciarEnderecoUseCase;
import com.example.mongodb.domain.port.input.ProcessarCepsUseCase;
import com.example.mongodb.presentation.dto.request.CepListRequest;
import com.example.mongodb.presentation.dto.request.EnderecoRequest;
import com.example.mongodb.presentation.dto.response.CepProcessamentoResponse;
import com.example.mongodb.presentation.dto.response.EnderecoResponse;
import com.example.mongodb.presentation.mapper.EnderecoControllerMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller REST para gerenciamento de endereços
 */
@RestController
@RequestMapping("/api/enderecos")
@RequiredArgsConstructor
@Tag(name = "Endereços", description = "API para gerenciamento de endereços brasileiros")
public class EnderecoController {

    private final GerenciarEnderecoUseCase gerenciarEnderecoUseCase;
    private final ProcessarCepsUseCase processarCepsUseCase;
    private final EnderecoControllerMapper mapper;

    @PostMapping("/processar-ceps")
    @Operation(
        summary = "Processar lista de CEPs",
        description = "Recebe uma lista de CEPs e envia os não cadastrados para processamento assíncrono"
    )
    public ResponseEntity<CepProcessamentoResponse> processarCeps(
            @RequestBody CepListRequest request) {
        
        ProcessarCepsUseCase.ResultadoProcessamento resultado = 
            processarCepsUseCase.processar(request.getCeps());
        
        CepProcessamentoResponse response = mapper.toResponse(resultado);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    @Operation(summary = "Criar endereço", description = "Cria um novo endereço")
    public ResponseEntity<EnderecoResponse> criar(@RequestBody EnderecoRequest request) {
        Endereco endereco = mapper.toDomain(request);
        Endereco enderecoSalvo = gerenciarEnderecoUseCase.criar(endereco);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(mapper.toResponse(enderecoSalvo));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar por ID", description = "Busca um endereço pelo ID")
    public ResponseEntity<EnderecoResponse> buscarPorId(
            @Parameter(description = "ID do endereço") @PathVariable String id) {
        
        return gerenciarEnderecoUseCase.buscarPorId(id)
            .map(mapper::toResponse)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cep/{cep}")
    @Operation(summary = "Buscar por CEP", description = "Busca um endereço pelo CEP")
    public ResponseEntity<EnderecoResponse> buscarPorCep(
            @Parameter(description = "CEP do endereço") @PathVariable String cep) {
        
        return gerenciarEnderecoUseCase.buscarPorCep(cep)
            .map(mapper::toResponse)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Listar todos", description = "Lista todos os endereços")
    public ResponseEntity<List<EnderecoResponse>> listarTodos() {
        List<EnderecoResponse> enderecos = gerenciarEnderecoUseCase.listarTodos()
            .stream()
            .map(mapper::toResponse)
            .collect(Collectors.toList());
        
        return ResponseEntity.ok(enderecos);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar endereço", description = "Atualiza um endereço existente")
    public ResponseEntity<EnderecoResponse> atualizar(
            @Parameter(description = "ID do endereço") @PathVariable String id,
            @RequestBody EnderecoRequest request) {
        
        Endereco endereco = mapper.toDomain(request);
        
        return gerenciarEnderecoUseCase.atualizar(id, endereco)
            .map(mapper::toResponse)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar endereço", description = "Deleta um endereço")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do endereço") @PathVariable String id) {
        
        boolean deletado = gerenciarEnderecoUseCase.deletar(id);
        return deletado 
            ? ResponseEntity.noContent().build() 
            : ResponseEntity.notFound().build();
    }
}

