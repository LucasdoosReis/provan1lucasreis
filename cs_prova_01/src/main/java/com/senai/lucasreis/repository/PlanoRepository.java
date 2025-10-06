package com.senai.lucasreis.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.senai.lucasreis.entity.Plano;

@Repository
public interface PlanoRepository extends JpaRepository<Plano, Long>{
    
}
