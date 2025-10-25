package com.atividade.demo.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.atividade.demo.models.EncomendaModel;
import com.atividade.demo.services.EncomendaService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequiredArgsConstructor
@RequestMapping("/encomendas")
public class EncomendaController {
    private final EncomendaService service;

    @GetMapping
    public ResponseEntity<List<EncomendaModel>> listarTodos() {
        List<EncomendaModel> lista = service.listarTodos();
        
        return ResponseEntity.ok().body(lista);
    }

    @PostMapping
    public ResponseEntity<EncomendaModel> criar(
        @RequestBody EncomendaModel novo) {
        EncomendaModel criado = service.criar(novo);
        
        if (criado == null) {
            return new ResponseEntity<>(criado, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(criado, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<EncomendaModel> atualizar(
        @PathVariable Integer id,
        @RequestBody EncomendaModel atualizado) {
        EncomendaModel modificado = service.atualizar(id, atualizado);
        
        if (modificado == null) {
            return new ResponseEntity<>(modificado, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(modificado, HttpStatus.OK);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
        @PathVariable Integer id) {
        service.deletar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
