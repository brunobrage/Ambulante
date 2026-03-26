package com.ambulante.marketplace.vendedor.dto;

public record VendedorResponse(
    Long id,
    String nome,
    Double latitude,
    Double longitude
) {}