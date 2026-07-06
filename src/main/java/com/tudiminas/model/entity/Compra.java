package com.tudiminas.model.entity;

import java.time.LocalDateTime;

public class Compra {

  private Integer id_compra;
  private Integer id_fornecedor;
  private LocalDateTime data_compra;
  private Double valor_total;
  private String numero_nota_fiscal;
  private String status_compra;

  // Relacionamento
  private Fornecedor fornecedor = new Fornecedor();

  public Integer getId_compra() {
    return id_compra;
  }

  public void setId_compra(Integer id_compra) {
    this.id_compra = id_compra;
  }

  public LocalDateTime getData_compra() {
    return data_compra;
  }

  public void setData_compra(LocalDateTime data_compra) {
    this.data_compra = data_compra;
  }

  public Double getValor_total() {
    return valor_total;
  }

  public void setValor_total(Double valor_total) {
    this.valor_total = valor_total;
  }

  public String getNumero_nota_fiscal() {
    return numero_nota_fiscal;
  }

  public void setNumero_nota_fiscal(String numero_nota_fiscal) {
    this.numero_nota_fiscal = numero_nota_fiscal;
  }

  public String getStatus_compra() {
    return status_compra;
  }

  public void setStatus_compra(String status_compra) {
    this.status_compra = status_compra;
  }

  public Integer getId_fornecedor() {
    return id_fornecedor;
  }

  public void setId_fornecedor(Integer id_fornecedor) {
    this.id_fornecedor = id_fornecedor;
  }

  public Fornecedor getFornecedor() {
    return fornecedor;
  }

  public void setFornecedor(Fornecedor fornecedor) {
    this.fornecedor = fornecedor;
  }
}
