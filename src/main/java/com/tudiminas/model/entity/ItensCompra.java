package com.tudiminas.model.entity;

import com.tudiminas.model.entity.Compra;

public class ItensCompra {

    Integer id_intem_compra;
    Integer id_compra;
    Integer id_ingrediente;
    Double quantidade;
    String unidade_medida;
    Double preco_unitario;

    Compra compra;
    Ingrediente ingrediente;

    public Integer getId_intem_compra() {
        return id_intem_compra;
    }

    public void setId_intem_compra(Integer id_intem_compra) {
        this.id_intem_compra = id_intem_compra;
    }

    public Integer getId_compra() {
        return id_compra;
    }

    public void setId_compra(Integer id_compra) {
        this.id_compra = id_compra;
    }

    public Integer getId_ingrediente() {
        return id_ingrediente;
    }

    public void setId_ingrediente(Integer id_ingrediente) {
        this.id_ingrediente = id_ingrediente;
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

    public Double getPreco_unitario() {
        return preco_unitario;
    }

    public void setPreco_unitario(Double preco_unitario) {
        this.preco_unitario = preco_unitario;
    }

    

}