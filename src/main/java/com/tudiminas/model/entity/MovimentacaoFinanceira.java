package com.tudiminas.model.entity;

import java.time.LocalDateTime;

public class MovimentacaoFinanceira {

  private Integer id_movimentacao;
  private LocalDateTime data_hora_movimentacao;
  private String tipo_movimentacao;
  private Double valor;
  private String descricao;
  private Pedido pedido = new Pedido();
  private Compra compra = new Compra();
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

  public Compra getCompra() {
    return compra;
  }

  public void setCompra(Compra compra) {
    this.compra = compra;
  }

  public String getForma_pagamento() {
    return forma_pagamento;
  }

  public void setForma_pagamento(String forma_pagamento) {
    this.forma_pagamento = forma_pagamento;
  }

  public Pedido getPedido() {
    return pedido;
  }

  public void setPedido(Pedido pedido) {
    this.pedido = pedido;
  }
}
