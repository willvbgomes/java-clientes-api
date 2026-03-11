package com.william.customer_api.dto;

public record ViaCepResponse(
    String cep,
    String logradouro,
    String bairro,
    String localidade,
    String uf,
    String estado) {
}
