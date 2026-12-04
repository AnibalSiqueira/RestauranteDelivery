package com.tudiminas.model.entity;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TransacaoComercial {

    private Integer id_transacao;
    private String tipo_transacao; // "compra" ou "venda"
    private Integer id_parte_relacionada; // id_fornecedor (compra) ou id_cliente (venda)
    private LocalDateTime data_transacao;
    private Double valor_total;
    private String numero_documento; // nota fiscal (compra) ou numero pedido (venda)
    private String status_transacao;
    private String forma_pagamento;
    private String observacao;

    // Relacionamentos
    private Fornecedor fornecedor;
    private List<ItensTransacao> itens = new ArrayList<>();

    public Integer getId_transacao() {
        return id_transacao;
    }

    public void setId_transacao(Integer id_transacao) {
        this.id_transacao = id_transacao;
    }

    public String getTipo_transacao() {
        return tipo_transacao;
    }

    public void setTipo_transacao(String tipo_transacao) {
        this.tipo_transacao = tipo_transacao;
    }

    public Integer getId_parte_relacionada() {
        return id_parte_relacionada;
    }

    public void setId_parte_relacionada(Integer id_parte_relacionada) {
        this.id_parte_relacionada = id_parte_relacionada;
    }

    public LocalDateTime getData_transacao() {
        return data_transacao;
    }

    public void setData_transacao(LocalDateTime data_transacao) {
        this.data_transacao = data_transacao;
    }

    public Double getValor_total() {
        return valor_total;
    }

    public void setValor_total(Double valor_total) {
        this.valor_total = valor_total;
    }

    public String getNumero_documento() {
        return numero_documento;
    }

    public void setNumero_documento(String numero_documento) {
        this.numero_documento = numero_documento;
    }

    public String getStatus_transacao() {
        return status_transacao;
    }

    public void setStatus_transacao(String status_transacao) {
        this.status_transacao = status_transacao;
    }

    public String getForma_pagamento() {
        return forma_pagamento;
    }

    public void setForma_pagamento(String forma_pagamento) {
        this.forma_pagamento = forma_pagamento;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    public List<ItensTransacao> getItens() {
        return itens;
    }

    public void setItens(List<ItensTransacao> itens) {
        this.itens = itens;
    }

    public void addItem(ItensTransacao item) {
        this.itens.add(item);
    }

    public boolean isCompra() {
        return "compra".equalsIgnoreCase(tipo_transacao);
    }

    public boolean isVenda() {
        return "venda".equalsIgnoreCase(tipo_transacao);
    }
}
