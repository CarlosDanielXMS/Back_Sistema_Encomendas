package com.atividade.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.demo.models.ContatoModel;
import com.atividade.demo.repositories.ContatoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ContatoService {
    private final ContatoRepository repo;

    public List<ContatoModel> listarTodos() {
        return repo.findAll();
    }

    public ContatoModel criar(ContatoModel novo) {
        return repo.save(novo);
    }

    public ContatoModel atualizar(Integer id, ContatoModel atualizado) {
        ContatoModel existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Contato não encontrado"));
            
        existente.setTipo(atualizado.getTipo());
        existente.setDescricao(atualizado.getDescricao());
        existente.setPessoa(atualizado.getPessoa());
        existente.setStatus(atualizado.getStatus());

        return repo.save(existente);
    }

    public void deletar(Integer id) {
        repo.deleteById(id);
    }
}
