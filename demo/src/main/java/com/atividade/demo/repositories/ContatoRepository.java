package com.atividade.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.atividade.demo.models.ContatoModel;

@Repository
public interface ContatoRepository extends JpaRepository<ContatoModel, Integer> {

}
