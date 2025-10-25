package com.atividade.demo.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.atividade.demo.models.ProdutoModel;
import com.atividade.demo.services.ProdutoService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequiredArgsConstructor
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoService service;

    @GetMapping
    public ResponseEntity<List<ProdutoModel>> listarTodos() {
        List<ProdutoModel> lista = service.listarTodos();
        
        return ResponseEntity.ok().body(lista);
    }

    @PostMapping
    public ResponseEntity<ProdutoModel> criar(
        @RequestBody ProdutoModel novo) {
        ProdutoModel criado = service.criar(novo);
        
        if (criado == null) {
            return new ResponseEntity<>(criado, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(criado, HttpStatus.CREATED);
    }

    @PutMapping("/{codigo}")
    public ResponseEntity<ProdutoModel> atualizar(
        @PathVariable Integer codigo,
        @RequestBody ProdutoModel atualizado) {
        ProdutoModel modificado = service.atualizar(codigo, atualizado);
        
        if (modificado == null) {
            return new ResponseEntity<>(modificado, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(modificado, HttpStatus.OK);
    }
    
    @DeleteMapping("/{codigo}")
    public ResponseEntity<Void> deletar(
        @PathVariable Integer codigo) {
        service.deletar(codigo);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
