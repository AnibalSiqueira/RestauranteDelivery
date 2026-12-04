package com.tudiminas.model.entity;

public class ItensTransacao {

    private Integer id_item_transacao;
    private Integer id_transacao;
    private Integer id_produto_ingrediente;
    private String tipo_item; // "produto" (venda) ou "ingrediente" (compra)
    private Double quantidade;
    private String unidade_medida;
    private Double preco_unitario;
    private Double subtotal;

    // Relacionamentos
    private TransacaoComercial transacao;
    private Produto produto;
    private Ingrediente ingrediente;

    public Integer getId_item_transacao() {
        return id_item_transacao;
    }

    public void setId_item_transacao(Integer id_item_transacao) {
        this.id_item_transacao = id_item_transacao;
    }

    public Integer getId_transacao() {
        return id_transacao;
    }

    public void setId_transacao(Integer id_transacao) {
        this.id_transacao = id_transacao;
    }

    public Integer getId_produto_ingrediente() {
        return id_produto_ingrediente;
    }

    public void setId_produto_ingrediente(Integer id_produto_ingrediente) {
        this.id_produto_ingrediente = id_produto_ingrediente;
    }

    public String getTipo_item() {
        return tipo_item;
    }

    public void setTipo_item(String tipo_item) {
        this.tipo_item = tipo_item;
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

    public Double getSubtotal() {
        if (subtotal == null && quantidade != null && preco_unitario != null) {
            return quantidade * preco_unitario;
        }
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public TransacaoComercial getTransacao() {
        return transacao;
    }

    public void setTransacao(TransacaoComercial transacao) {
        this.transacao = transacao;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    public boolean isTipoProduto() {
        return "produto".equalsIgnoreCase(tipo_item);
    }

    public boolean isTipoIngrediente() {
        return "ingrediente".equalsIgnoreCase(tipo_item);
    }
}
