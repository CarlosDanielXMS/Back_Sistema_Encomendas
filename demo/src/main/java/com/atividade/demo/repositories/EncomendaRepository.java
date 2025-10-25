package com.atividade.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.atividade.demo.models.EncomendaModel;

@Repository
public interface EncomendaRepository extends JpaRepository<EncomendaModel, Integer> {

}
