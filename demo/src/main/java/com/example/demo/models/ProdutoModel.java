package com.example.demo.models;

import com.example.demo.Enum.StatusProduto;
import jakarta.persistence.*;

@Entity
public class ProdutoModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Double preco;
    private Integer quatidadeEmEstoque;
    @Enumerated(EnumType.STRING)
    private StatusProduto status;

    public StatusProduto getStatus() {
        return status;
    }

    public void setStatus(StatusProduto status) {
        this.status = status;
    }

    public ProdutoModel() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getPreco() {
        return preco;
    }

    public void setPreco(Double preco) {
        this.preco = preco;
    }

    public Integer getQuatidadeEmEstoque() {
        return quatidadeEmEstoque;
    }

    public void setQuatidadeEmEstoque(Integer quatidadeEmEstoque) {
        this.quatidadeEmEstoque = quatidadeEmEstoque;
    }
}

