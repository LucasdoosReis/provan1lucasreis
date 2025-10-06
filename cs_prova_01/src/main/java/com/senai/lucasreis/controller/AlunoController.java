package com.senai.lucasreis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.senai.lucasreis.dto.AlunoRequestAlterarDTO;
import com.senai.lucasreis.dto.AlunoRequestRegistroDTO;
import com.senai.lucasreis.dto.AlunoResponseDTO;
import com.senai.lucasreis.dto.AlunoResponseListDTO;
import com.senai.lucasreis.service.AlunoService;

@RestController
@RequestMapping("api/v2/aluno")
public class AlunoController {
    @Autowired
    AlunoService alunoService;

    @GetMapping("/{id}")
    public AlunoResponseDTO buscarPorId(@PathVariable Long id){
        System.out.println("Executo buscarPorId no AlunoController");
        return alunoService.buscarPorId(id);
    }

    @GetMapping
    public List<AlunoResponseListDTO> buscarTodos(){
        System.out.println("Executo buscarTodos no AlunoController");
        return alunoService.buscarTodos();
    }

    /*
    @GetMapping("/validar/entrada/{id}")
    public boolean validarEntrada(@PathVariable Long id){
        System.out.println("Executo validarEntrada no AlunoController");
        return alunoService.validarEntrada(id);
    }
    */

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AlunoResponseDTO registrarAluno(@RequestBody AlunoRequestRegistroDTO alunoRequestDTO){
        System.out.println("Executo registrarAluno no AlunoController");
        return alunoService.registrarAluno(alunoRequestDTO);
    }

    @PutMapping
    public AlunoResponseDTO alterarRegistroAluno(@RequestBody AlunoRequestAlterarDTO alunoRequestDTO){
        System.out.println("Executo alterarRegistroAluno no AlunoController");
        return alunoService.alterarAluno(alunoRequestDTO);
    }
    
}
