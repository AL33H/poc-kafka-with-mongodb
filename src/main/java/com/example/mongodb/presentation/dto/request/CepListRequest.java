package com.example.mongodb.presentation.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * DTO de requisição para lista de CEPs
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CepListRequest {
    private List<String> ceps;
}

