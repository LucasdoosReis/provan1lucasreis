package com.senai.lucasreis.mapper;

import org.springframework.stereotype.Component;

import com.senai.lucasreis.dto.PlanoRequestDTO;
import com.senai.lucasreis.dto.PlanoResponseDTO;
import com.senai.lucasreis.entity.Plano;

@Component
public class PlanoMapper {
    public Plano toEntity(PlanoRequestDTO dto){
        Plano plano = new Plano();
        plano.setId(dto.id());
        plano.setNome(dto.nome());
        plano.setDescricao(dto.descricao());
        plano.setValor_mensal(dto.valor_mensal());
        return plano;
    }

    public PlanoResponseDTO toResponseDTO(Plano plano){
        PlanoResponseDTO planoResponseDTO = new PlanoResponseDTO(
            plano.getId(),
            plano.getNome(),
            plano.getDescricao(),
            plano.getValor_mensal());
        return planoResponseDTO;
    }
}
