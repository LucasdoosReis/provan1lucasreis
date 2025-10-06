package com.senai.lucasreis.dto;


import java.time.LocalDate;
import java.util.List;

import com.senai.lucasreis.entity.enums.StatusAluno;

public record AlunoResponseDTO(
    Long id,
    String nome,
    String cpf,
    LocalDate data_nascimento,
    LocalDate data_ingressao,
    StatusAluno statusAluno,
    PlanoResponseDTO plano, 
    List<TreinoResponseDTO> treinos
) {}
