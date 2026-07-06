package com.tudiminas.model.entity;

import java.util.List;

public class Receita {

    private Integer id_receita;
    private Integer id_produto;
    private Integer id_semi_produto;
    private String descricao_receita;
    private Integer porcoes;

    // Relacionamentos
    private Produto produto = new Produto();
    private SemiProduto semiProduto = new SemiProduto();
    private List<ReceitaIngrediente> ingredientes;

    public Integer getId_receita() {
        return id_receita;
    }

    public void setId_receita(Integer id_receita) {
        this.id_receita = id_receita;
    }

    public Integer getId_produto() {
        return id_produto;
    }

    public void setId_produto(Integer id_produto) {
        this.id_produto = id_produto;
    }

    public Integer getId_semi_produto() {
        return id_semi_produto;
    }

    public void setId_semi_produto(Integer id_semi_produto) {
        this.id_semi_produto = id_semi_produto;
    }

    public String getDescricao_receita() {
        return descricao_receita;
    }

    public void setDescricao_receita(String descricao_receita) {
        this.descricao_receita = descricao_receita;
    }

    public Integer getPorcoes() {
        return porcoes;
    }

    public void setPorcoes(Integer porcoes) {
        this.porcoes = porcoes;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public SemiProduto getSemiProduto() {
        return semiProduto;
    }

    public void setSemiProduto(SemiProduto semiProduto) {
        this.semiProduto = semiProduto;
    }

    public List<ReceitaIngrediente> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(List<ReceitaIngrediente> ingredientes) {
        this.ingredientes = ingredientes;
    }
}