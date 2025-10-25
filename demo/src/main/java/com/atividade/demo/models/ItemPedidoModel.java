package com.atividade.demo.models;

import com.atividade.demo.enums.GeneralStatus;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "ItensPedidos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemPedidoModel {

    @EmbeddedId
    private ItemPedidoId id;

    @ManyToOne
    @JoinColumn(name="idEncomenda", insertable=false, updatable=false)
    private EncomendaModel encomenda;

    @ManyToOne
    @JoinColumn(name="idProduto", insertable=false, updatable=false)
    private ProdutoModel produto;

    @Column(name = "quantidade", nullable = false)
    private Integer quantidade;

    @Column(name = "valorUnitario", nullable = false, precision = 2)
    private Double valorUnitario;

    @Column(name = "valorTotal", nullable = false, precision = 2)
    private Double valorTotal;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private GeneralStatus status;
}
