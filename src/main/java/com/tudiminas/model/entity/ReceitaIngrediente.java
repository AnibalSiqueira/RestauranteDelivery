package com.tudiminas.model.entity;

public class ReceitaIngrediente {

    private Integer id_receita_ingrediente;
    private Integer id_receita;
    private Integer id_ingrediente;
    private Integer id_semi_produto;
    private Double quantidade;
    private String unidade_medida;

    // Relacionamentos
    private Receita receita = new Receita();
    private Ingrediente ingrediente = new Ingrediente();
    private SemiProduto semiProduto = new SemiProduto();

    public Integer getId_receita_ingrediente() {
        return id_receita_ingrediente;
    }

    public void setId_receita_ingrediente(Integer id_receita_ingrediente) {
        this.id_receita_ingrediente = id_receita_ingrediente;
    }

    public Integer getId_receita() {
        return id_receita;
    }

    public void setId_receita(Integer id_receita) {
        this.id_receita = id_receita;
    }

    public Integer getId_ingrediente() {
        return id_ingrediente;
    }

    public void setId_ingrediente(Integer id_ingrediente) {
        this.id_ingrediente = id_ingrediente;
    }

    public Integer getId_semi_produto() {
        return id_semi_produto;
    }

    public void setId_semi_produto(Integer id_semi_produto) {
        this.id_semi_produto = id_semi_produto;
    }

    public Double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Double quantidade) {
        this.quantidade = quantidade;
    }

    public String getUnidade_medida() {
        return unidade_medida;
    }

    public void setUnidade_medida(String unidade_medida) {
        this.unidade_medida = unidade_medida;
    }

    public Receita getReceita() {
        return receita;
    }

    public void setReceita(Receita receita) {
        this.receita = receita;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    public SemiProduto getSemiProduto() {
        return semiProduto;
    }

    public void setSemiProduto(SemiProduto semiProduto) {
        this.semiProduto = semiProduto;
    }
}