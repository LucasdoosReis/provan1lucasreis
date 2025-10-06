package com.senai.lucasreis.dto;

import java.time.LocalDate;
import java.util.List;

import com.senai.lucasreis.entity.enums.StatusAluno;

public record AlunoRequestAlterarDTO(
    Long id,
    String nome,
    String cpf,
    LocalDate data_nascimento,
    StatusAluno statusAluno,
    Long plano_id,
    List<Long> treinos
) {}
