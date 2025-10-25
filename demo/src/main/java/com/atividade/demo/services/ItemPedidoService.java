package com.atividade.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.demo.models.ItemPedidoId;
import com.atividade.demo.models.ItemPedidoModel;
import com.atividade.demo.repositories.ItemPedidoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ItemPedidoService {
    private final ItemPedidoRepository repo;

    public List<ItemPedidoModel> listarTodos() {
        return repo.findAll();
    }

    public ItemPedidoModel criar(ItemPedidoModel novo) {
        return repo.save(novo);
    }

    public ItemPedidoModel atualizar(ItemPedidoId id, ItemPedidoModel atualizado) {
        ItemPedidoModel existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Item do Pedido não encontrado"));
            
        existente.setQuantidade(atualizado.getQuantidade());
        existente.setValorUnitario(atualizado.getValorUnitario());
        existente.setValorTotal(atualizado.getValorTotal());
        existente.setStatus(atualizado.getStatus());

        return repo.save(existente);
    }

    public void deletar(ItemPedidoId id) {
        repo.deleteById(id);
    }
}
