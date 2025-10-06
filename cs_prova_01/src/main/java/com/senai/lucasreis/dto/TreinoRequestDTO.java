package com.senai.lucasreis.dto;

import com.senai.lucasreis.entity.enums.NivelTreino;

public record TreinoRequestDTO(
    Long id,
    String nome,
    String descricao,
    NivelTreino nivelTreino
) {}
