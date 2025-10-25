package com.atividade.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.demo.models.ProdutoModel;
import com.atividade.demo.repositories.ProdutoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProdutoService {
    private final ProdutoRepository repo;

    public List<ProdutoModel> listarTodos() {
        return repo.findAll();
    }

    public ProdutoModel criar(ProdutoModel novo) {
        return repo.save(novo);
    }

    public ProdutoModel atualizar(Integer codigo, ProdutoModel atualizado) {
        ProdutoModel existente = repo.findById(codigo)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
            
        existente.setDescricao(atualizado.getDescricao());
        existente.setValor(atualizado.getValor());
        existente.setStatus(atualizado.getStatus());

        return repo.save(existente);
    }

    public void deletar(Integer codigo) {
        repo.deleteById(codigo);
    }
}
