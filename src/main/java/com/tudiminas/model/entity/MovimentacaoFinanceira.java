package com.tudiminas.model.entity;

import java.time.LocalDateTime;

public class MovimentacaoFinanceira {

  private Integer id_movimentacao;
  private LocalDateTime data_hora_movimentacao;
  private String tipo_movimentacao;
  private Double valor;
  private String descricao;
  private TransacaoComercial transacao = new TransacaoComercial();
  private String forma_pagamento;

  public Integer getId_movimentacao() {
    return id_movimentacao;
  }

  public void setId_movimentacao(Integer id_movimentacao) {
    this.id_movimentacao = id_movimentacao;
  }

  public LocalDateTime getData_hora_movimentacao() {
    return data_hora_movimentacao;
  }

  public void setData_hora_movimentacao(LocalDateTime data_hora_movimentacao) {
    this.data_hora_movimentacao = data_hora_movimentacao;
  }

  public String getTipo_movimentacao() {
    return tipo_movimentacao;
  }

  public void setTipo_movimentacao(String tipo_movimentacao) {
    this.tipo_movimentacao = tipo_movimentacao;
  }

  public Double getValor() {
    return valor;
  }

  public void setValor(Double valor) {
    this.valor = valor;
  }

  public String getDescricao() {
    return descricao;
  }

  public void setDescricao(String descricao) {
    this.descricao = descricao;
  }

  public TransacaoComercial getTransacao() {
    return transacao;
  }

  public void setTransacao(TransacaoComercial transacao) {
    this.transacao = transacao;
  }

  public String getForma_pagamento() {
    return forma_pagamento;
  }

  public void setForma_pagamento(String forma_pagamento) {
    this.forma_pagamento = forma_pagamento;
  }

  @Deprecated
  public Compra getCompra() {
    if (transacao != null && transacao.isCompra()) {
      Compra c = new Compra();
      c.setId_compra(transacao.getId_transacao());
      c.setNumero_nota_fiscal(transacao.getNumero_documento());
      c.setValor_total(transacao.getValor_total());
      return c;
    }
    return null;
  }

  @Deprecated
  public void setCompra(Compra compra) {
    if (compra != null) {
      this.transacao.setId_transacao(compra.getId_compra());
      this.transacao.setTipo_transacao("compra");
      this.transacao.setNumero_documento(compra.getNumero_nota_fiscal());
      this.transacao.setValor_total(compra.getValor_total());
    }
  }

  @Deprecated
  public Pedido getPedido() {
    if (transacao != null && transacao.isVenda()) {
      Pedido p = new Pedido();
      p.setId_pedido(transacao.getId_transacao());
      p.setValor_total(transacao.getValor_total());
      return p;
    }
    return null;
  }

  @Deprecated
  public void setPedido(Pedido pedido) {
    if (pedido != null) {
      this.transacao.setId_transacao(pedido.getId_pedido());
      this.transacao.setTipo_transacao("venda");
      this.transacao.setValor_total(pedido.getValor_total());
    }
  }
}