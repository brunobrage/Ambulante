package com.ambulante.marketplace.vendedor.dto;

public record VendedorRequest(
    String nome,
    Double latitude,
    Double longitude
) {}
