package com.senai.lucasreis.dto;

import java.math.BigDecimal;

public record PlanoRequestDTO(
    Long id,
    String nome,
    String descricao,
    BigDecimal valor_mensal
) {}
