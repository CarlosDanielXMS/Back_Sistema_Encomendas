package com.atividade.demo.models;

import java.time.LocalDateTime;

import com.atividade.demo.enums.EncomendaStatus;
import com.atividade.demo.enums.FormasDePagamento;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Encomendas")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EncomendaModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name="idPessoa", nullable=false, referencedColumnName="id")
    private PessoaModel pessoa;

    @Column(name = "data", nullable = false)
    private LocalDateTime data;

    @Column(name = "valorTotal", nullable = false, precision = 2)
    private Double valorTotal;

    @Enumerated(EnumType.STRING)
    private FormasDePagamento formaDePagamento;

    @Enumerated(EnumType.STRING)
    @Column(name = "satus", nullable = false)
    private EncomendaStatus status;
}
