package com.senai.lucasreis.dto;

import java.time.LocalDate;

public record AlunoRequestRegistroDTO(
    String nome,
    String cpf,
    LocalDate data_nascimento
) {}
