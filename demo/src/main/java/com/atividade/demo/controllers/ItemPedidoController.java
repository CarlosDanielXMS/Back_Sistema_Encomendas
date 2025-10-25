package com.atividade.demo.controllers;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

import com.atividade.demo.models.ItemPedidoId;
import com.atividade.demo.models.ItemPedidoModel;
import com.atividade.demo.services.ItemPedidoService;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequiredArgsConstructor
@RequestMapping("/itens-pedidos")
public class ItemPedidoController {
    private final ItemPedidoService service;

    @GetMapping
    public ResponseEntity<List<ItemPedidoModel>> listarTodos() {
        List<ItemPedidoModel> lista = service.listarTodos();
        
        return ResponseEntity.ok().body(lista);
    }

    @PostMapping
    public ResponseEntity<ItemPedidoModel> criar(
        @RequestBody ItemPedidoModel novo) {
        ItemPedidoModel criado = service.criar(novo);
        
        if (criado == null) {
            return new ResponseEntity<>(criado, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(criado, HttpStatus.CREATED);
    }

    @PutMapping("/{idEncomenda}/{idProduto}")
    public ResponseEntity<ItemPedidoModel> atualizar(
        @PathVariable Integer idEncomenda,
        @PathVariable Integer idProduto,
        @RequestBody ItemPedidoModel atualizado) {
        ItemPedidoId id = new ItemPedidoId(idEncomenda, idProduto);
        ItemPedidoModel modificado = service.atualizar(id, atualizado);
        
        if (modificado == null) {
            return new ResponseEntity<>(modificado, HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(modificado, HttpStatus.OK);
    }
    
    @DeleteMapping("/{idEncomenda}/{idProduto}")
    public ResponseEntity<Void> deletar(
        @PathVariable Integer idEncomenda,
        @PathVariable Integer idProduto) {
        ItemPedidoId id = new ItemPedidoId(idEncomenda, idProduto);
        service.deletar(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
