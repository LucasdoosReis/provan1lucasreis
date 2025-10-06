package com.senai.lucasreis.mapper;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

import com.senai.lucasreis.dto.AlunoRequestAlterarDTO;
import com.senai.lucasreis.dto.AlunoRequestRegistroDTO;
import com.senai.lucasreis.dto.AlunoResponseDTO;
import com.senai.lucasreis.dto.AlunoResponseListDTO;
import com.senai.lucasreis.dto.PlanoResponseDTO;
import com.senai.lucasreis.dto.TreinoResponseDTO;
import com.senai.lucasreis.entity.Aluno;
import com.senai.lucasreis.entity.AlunoTreinoVinculo;
import com.senai.lucasreis.entity.Plano;
import com.senai.lucasreis.entity.enums.StatusAluno;

@Component
public class AlunoMapper {

    public Aluno toEntity(AlunoRequestRegistroDTO dto){
        Aluno aluno = new Aluno();
        aluno.setNome(dto.nome());
        aluno.setCpf(dto.cpf());
        aluno.setData_nascimento(dto.data_nascimento());
        aluno.setStatus(StatusAluno.INATIVO);
        aluno.setPlano(null);
        aluno.setTreinos(new ArrayList<AlunoTreinoVinculo>());
        return aluno;
    }

    public Aluno toEntity(AlunoRequestAlterarDTO dto, Plano plano){
        Aluno aluno = new Aluno();
        aluno.setId(dto.id());
        aluno.setNome(dto.nome());
        aluno.setCpf(dto.cpf());
        aluno.setData_nascimento(dto.data_nascimento());
        aluno.setStatus(dto.statusAluno());
        aluno.setPlano(plano);
        aluno.setTreinos(new ArrayList<AlunoTreinoVinculo>());
        return aluno;
    }

    public AlunoResponseDTO toResponseDTO(Aluno aluno, PlanoResponseDTO planoDTO, List<TreinoResponseDTO> treinosDTO){
        AlunoResponseDTO alunoResponseDTO = new AlunoResponseDTO(
            aluno.getId(),
            aluno.getNome(),
            aluno.getCpf(),
            aluno.getData_nascimento(),
            aluno.getData_ingressao(),
            aluno.getStatus(),
            planoDTO,
            treinosDTO);
            
        return alunoResponseDTO;
    }

    public AlunoResponseListDTO toResponseListDTO(Aluno aluno){
        AlunoResponseListDTO alunoResponseListDTO = new AlunoResponseListDTO(
            aluno.getId(),
            aluno.getNome()
            );
        return alunoResponseListDTO;
    }
}
