package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Fornecedor;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FornecedorDao extends GenericDAO<Fornecedor> {

    public void salvarFornecedor(Fornecedor objFornecedor) {
        String sql = "INSERT INTO tb_fornecedores(cnpj_fornecedor, razao_social_fornecedor, nome_fantasia_fornecedor, endereco_fornecedor, telefone_fornecedor, email_fornecedor, ativo) VALUES(?,?,?,?,?,?,?)";
        this.save(sql, objFornecedor.getCnpj_fornecedor(), objFornecedor.getRazao_social_fornecedor(), objFornecedor.getNome_fantasia_fornecedor(), objFornecedor.getEndereco_fornecedor(), objFornecedor.getTelefone_fornecedor(), objFornecedor.getEmail_fornecedor(), objFornecedor.getAtivo());
    }

    public void alterarFornecedor(Fornecedor objFornecedor) {
        String sql = "UPDATE tb_fornecedores SET cnpj_fornecedor=?, razao_social_fornecedor=?, nome_fantasia_fornecedor=?, endereco_fornecedor=?, telefone_fornecedor=?, email_fornecedor=?, ativo=? WHERE id_fornecedor=?";
        this.save(sql, objFornecedor.getCnpj_fornecedor(), objFornecedor.getRazao_social_fornecedor(), objFornecedor.getNome_fantasia_fornecedor(), objFornecedor.getEndereco_fornecedor(), objFornecedor.getTelefone_fornecedor(), objFornecedor.getEmail_fornecedor(), objFornecedor.getAtivo(), objFornecedor.getId_fornecedor());
    }

    public void excluirFornecedor(Fornecedor objFornecedor) {
        String sql = "DELETE FROM tb_fornecedores WHERE id_fornecedor=?";
        this.save(sql, objFornecedor.getId_fornecedor());
    }

    public Fornecedor buscarFornecedorPorId(int id) {
        String sql = "SELECT * FROM tb_fornecedores WHERE id_fornecedor=?";
        return (Fornecedor) this.buscarPorId(sql, new FornecedorRowMapper(), id);
    }

    public List<Fornecedor>
    buscarTodosFornecedores() {
        String sql = "SELECT * FROM tb_fornecedores";
        return this.buscarTodos(sql, new FornecedorRowMapper());
    }

    public static class FornecedorRowMapper implements RowMapper<Fornecedor> {
        @Override
        public Fornecedor mapRow(ResultSet rs) throws SQLException {
            Fornecedor f = new Fornecedor();

            f.setId_fornecedor(rs.getInt("id_fornecedor"));
            f.setCnpj_fornecedor(rs.getString("cnpj_fornecedor"));
            f.setRazao_social_fornecedor(rs.getString("razao_social_fornecedor"));
            f.setNome_fantasia_fornecedor(rs.getString("nome_fantasia_fornecedor"));
            f.setEndereco_fornecedor(rs.getString("endereco_fornecedor"));
            f.setTelefone_fornecedor(rs.getString("telefone_fornecedor"));
            f.setEmail_fornecedor(rs.getString("email_fornecedor"));
            f.setAtivo(rs.getBoolean("ativo"));

            return f;
        }
    }

}
