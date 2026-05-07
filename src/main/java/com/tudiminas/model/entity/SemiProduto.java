package com.tudiminas.model.entity;

public class SemiProduto {
    private Integer id_semi_produto;
    private String nome_semi_produto;
    private String descricao_semi_produto;
    private String unidade_medida;
    private Double estoque_atual;
    private Double custo_producao;

    public Integer getId_semi_produto() {
        return id_semi_produto;
    }

    public void setId_semi_produto(Integer id_semi_produto) {
        this.id_semi_produto = id_semi_produto;
    }

    public String getNome_semi_produto() {
        return nome_semi_produto;
    }

    public void setNome_semi_produto(String nome_semi_produto) {
        this.nome_semi_produto = nome_semi_produto;
    }

    public String getDescricao_semi_produto() {
        return descricao_semi_produto;
    }

    public void setDescricao_semi_produto(String descricao_semi_produto) {
        this.descricao_semi_produto = descricao_semi_produto;
    }

    public String getUnidade_medida() {
        return unidade_medida;
    }

    public void setUnidade_medida(String unidade_medida) {
        this.unidade_medida = unidade_medida;
    }

    public Double getEstoque_atual() {
        return estoque_atual;
    }

    public void setEstoque_atual(Double estoque_atual) {
        this.estoque_atual = estoque_atual;
    }

    public Double getCusto_producao() {
        return custo_producao;
    }

    public void setCusto_producao(Double custo_producao) {
        this.custo_producao = custo_producao;
    }
}
