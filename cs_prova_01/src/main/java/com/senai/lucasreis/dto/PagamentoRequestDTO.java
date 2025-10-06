package com.senai.lucasreis.dto;

import java.math.BigDecimal;

import com.senai.lucasreis.entity.enums.FormaPagamento;

public record PagamentoRequestDTO(
    Long id,
    BigDecimal valor,
    FormaPagamento formaPagamento,
    Long aluno
) {}
