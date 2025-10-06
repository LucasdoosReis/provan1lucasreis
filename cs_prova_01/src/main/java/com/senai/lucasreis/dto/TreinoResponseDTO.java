package com.senai.lucasreis.dto;

import com.senai.lucasreis.entity.enums.NivelTreino;

public record TreinoResponseDTO(
    Long id,
    String nome,
    String descricao,
    NivelTreino nivelTreino
) {}
