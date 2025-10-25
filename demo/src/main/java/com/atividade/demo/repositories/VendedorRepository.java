package com.atividade.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.atividade.demo.models.VendedorModel;

@Repository
public interface VendedorRepository extends JpaRepository<VendedorModel, Integer> {

}
