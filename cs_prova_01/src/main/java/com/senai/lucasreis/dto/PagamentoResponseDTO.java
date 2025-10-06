package com.senai.lucasreis.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.senai.lucasreis.entity.enums.FormaPagamento;
import com.senai.lucasreis.entity.enums.StatusPagamento;

public record PagamentoResponseDTO(
    Long id,
    LocalDate data_pagamento,
    BigDecimal valor,
    StatusPagamento status,
    FormaPagamento formaPagamento,
    AlunoResponseListDTO aluno
) {}
