package com.atividade.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.demo.models.EncomendaModel;
import com.atividade.demo.repositories.EncomendaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EncomendaService {
    private final EncomendaRepository repo;

    public List<EncomendaModel> listarTodos() {
        return repo.findAll();
    }

    public EncomendaModel criar(EncomendaModel novo) {
        return repo.save(novo);
    }

    public EncomendaModel atualizar(Integer id, EncomendaModel atualizado) {
        EncomendaModel existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Encomenda não encontrada"));
            
        existente.setPessoa(atualizado.getPessoa());
        existente.setData(atualizado.getData());
        existente.setValorTotal(atualizado.getValorTotal());
        existente.setFormaDePagamento(atualizado.getFormaDePagamento());
        existente.setStatus(atualizado.getStatus());

        return repo.save(existente);
    }

    public void deletar(Integer id) {
        repo.deleteById(id);
    }
}
