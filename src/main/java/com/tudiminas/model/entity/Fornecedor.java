package com.tudiminas.model.entity;

public class Fornecedor {
    private Integer id_fornecedor;
    private String cnpj_fornecedor;
    private String razao_social_fornecedor;
    private String nome_fantasia_fornecedor;
    private String endereco_fornecedor;
    private String telefone_fornecedor;
    private String email_fornecedor;
    private Boolean ativo;

    public Integer getId_fornecedor() {
        return id_fornecedor;
    }

    public void setId_fornecedor(Integer id_fornecedor) {
        this.id_fornecedor = id_fornecedor;
    }

    public String getCnpj_fornecedor() {
        return cnpj_fornecedor;
    }

    public void setCnpj_fornecedor(String cnpj_fornecedor) {
        this.cnpj_fornecedor = cnpj_fornecedor;
    }

    public String getRazao_social_fornecedor() {
        return razao_social_fornecedor;
    }

    public void setRazao_social_fornecedor(String razao_social_fornecedor) {
        this.razao_social_fornecedor = razao_social_fornecedor;
    }

    public String getNome_fantasia_fornecedor() {
        return nome_fantasia_fornecedor;
    }

    public void setNome_fantasia_fornecedor(String nome_fantasia_fornecedor) {
        this.nome_fantasia_fornecedor = nome_fantasia_fornecedor;
    }

    public String getEndereco_fornecedor() {
        return endereco_fornecedor;
    }

    public void setEndereco_fornecedor(String endereco_fornecedor) {
        this.endereco_fornecedor = endereco_fornecedor;
    }

    public String getTelefone_fornecedor() {
        return telefone_fornecedor;
    }

    public void setTelefone_fornecedor(String telefone_fornecedor) {
        this.telefone_fornecedor = telefone_fornecedor;
    }

    public String getEmail_fornecedor() {
        return email_fornecedor;
    }

    public void setEmail_fornecedor(String email_fornecedor) {
        this.email_fornecedor = email_fornecedor;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
