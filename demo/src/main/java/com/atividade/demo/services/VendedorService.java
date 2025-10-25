package com.atividade.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.demo.models.VendedorModel;
import com.atividade.demo.repositories.VendedorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VendedorService {
    private final VendedorRepository repo;

    public List<VendedorModel> listarTodos() {
        return repo.findAll();
    }

    public VendedorModel criar(VendedorModel novo) {
        return repo.save(novo);
    }

    public VendedorModel atualizar(Integer id, VendedorModel atualizado) {
        VendedorModel existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Vendedor não encontrado"));
            
        existente.setNome(atualizado.getNome());
        existente.setLogin(atualizado.getLogin());
        existente.setSenha(atualizado.getSenha());
        existente.setCpf(atualizado.getCpf());
        existente.setComissao(atualizado.getComissao());
        existente.setStatus(atualizado.getStatus());

        return repo.save(existente);
    }

    public void deletar(Integer id) {
        repo.deleteById(id);
    }
}
