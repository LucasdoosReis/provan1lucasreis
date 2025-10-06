package com.senai.lucasreis.dto;

import java.math.BigDecimal;

public record PlanoResponseDTO(
    Long id,
    String nome,
    String descricao,
    BigDecimal valor_mensal
) {}
