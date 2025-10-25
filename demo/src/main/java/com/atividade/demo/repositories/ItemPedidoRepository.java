package com.atividade.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.atividade.demo.models.ItemPedidoId;
import com.atividade.demo.models.ItemPedidoModel;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedidoModel, ItemPedidoId> {

}
