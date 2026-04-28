package com.tudiminas.model.entity;

public class Ingrediente {

    private Integer id_ingrediente;
    private String nome_ingredienet;
    private String unidade_medida;
    private Double estoque_atual;
    private Double estoque_minimo;
    private Double custo_unitario;

    public Integer getId_ingrediente() {
        return id_ingrediente;
    }

    public void setId_ingrediente(Integer id_ingrediente) {
        this.id_ingrediente = id_ingrediente;
    }

    public String getNome_ingredienet() {
        return nome_ingredienet;
    }

    public void setNome_ingredienet(String nome_ingredienet) {
        this.nome_ingredienet = nome_ingredienet;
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

    public Double getEstoque_minimo() {
        return estoque_minimo;
    }

    public void setEstoque_minimo(Double estoque_minimo) {
        this.estoque_minimo = estoque_minimo;
    }

    public Double getCusto_unitario() {
        return custo_unitario;
    }

    public void setCusto_unitario(Double custo_unitario) {
        this.custo_unitario = custo_unitario;
    }
}
