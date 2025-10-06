package com.senai.lucasreis.mapper;

import org.springframework.stereotype.Component;

import com.senai.lucasreis.dto.TreinoRequestDTO;
import com.senai.lucasreis.dto.TreinoResponseDTO;
import com.senai.lucasreis.entity.Treino;

@Component
public class TreinoMapper {
    public Treino toEntity(TreinoRequestDTO dto){
        Treino treino = new Treino();
        treino.setId(dto.id());
        treino.setNome(dto.nome());
        treino.setDescricao(dto.descricao());
        treino.setNivelTreino(dto.nivelTreino());
        return treino;
    }

    public TreinoResponseDTO toResponseDTO(Treino treino){
        TreinoResponseDTO treinoResponseDTO = new TreinoResponseDTO(
            treino.getId(),
            treino.getNome(),
            treino.getDescricao(),
            treino.getNivelTreino());
            return treinoResponseDTO;
    }
}
