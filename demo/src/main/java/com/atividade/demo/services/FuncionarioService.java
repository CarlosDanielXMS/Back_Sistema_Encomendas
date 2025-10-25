package com.atividade.demo.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.atividade.demo.models.FuncionarioModel;
import com.atividade.demo.repositories.FuncionarioRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class FuncionarioService {
    private final FuncionarioRepository repo;

    public List<FuncionarioModel> listarTodos() {
        return repo.findAll();
    }

    public FuncionarioModel criar(FuncionarioModel novo) {
        return repo.save(novo);
    }

    public FuncionarioModel atualizar(Integer id, FuncionarioModel atualizado) {
        FuncionarioModel existente = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Funcionário não encontrado"));
            
        existente.setNome(atualizado.getNome());
        existente.setLogin(atualizado.getLogin());
        existente.setSenha(atualizado.getSenha());
        existente.setCpf(atualizado.getCpf());
        existente.setSalario(atualizado.getSalario());
        existente.setStatus(atualizado.getStatus());

        return repo.save(existente);
    }

    public void deletar(Integer id) {
        repo.deleteById(id);
    }
}
