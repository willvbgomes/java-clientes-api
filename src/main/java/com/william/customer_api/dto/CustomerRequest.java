package com.william.customer_api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CustomerRequest(
    @NotBlank(message = "O nome é obrigatório") String nome,
    @NotBlank(message = "O CEP é obrigatório") @Size(min = 8, max = 8, message = "O CEP deve conter 8 caracteres (apenas números)") String cep) {
}
