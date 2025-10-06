package com.senai.lucasreis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.lucasreis.entity.Treino;

@Repository
public interface TreinoRepository extends JpaRepository<Treino, Long>{
    
}
