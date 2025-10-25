package com.atividade.demo.models;

import com.atividade.demo.enums.GeneralStatus;
import com.atividade.demo.enums.TiposDeContatos;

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
@Table(name = "Contatos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ContatoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false, length = 20)
    private TiposDeContatos tipo;

    @Column(name = "descricao", nullable = false, length = 100)
    private String descricao;

    @ManyToOne(cascade = CascadeType.MERGE)
    @JoinColumn(name="idPessoa", nullable=false, referencedColumnName="id")
    private PessoaModel pessoa;

    @Enumerated(EnumType.STRING)
    @Column(name = "satus", nullable = false)
    private GeneralStatus status;
}
