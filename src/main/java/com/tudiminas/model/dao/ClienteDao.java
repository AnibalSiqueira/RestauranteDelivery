package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Cliente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDao extends GenericDAO<Cliente> {

    public void salvarCliente(Cliente cliente) {
        String sql = "INSERT INTO tb_clientes(nome_cliente, telefone_cliente, email_cliente, endereco_cliente, ativo) VALUES(?,?,?,?,?)";
        this.save(sql, cliente.getNome_cliente(), cliente.getTelefone_cliente(), cliente.getEmail_cliente(), cliente.getEndereco_cliente(), cliente.getAtivo());
    }

    public void alterarCliente(Cliente cliente) {
        String sql = "UPDATE tb_clientes SET nome_cliente=?, telefone_cliente=?, email_cliente=?, endereco_cliente=?, ativo=? WHERE id_cliente=?";
        this.save(sql, cliente.getNome_cliente(), cliente.getTelefone_cliente(), cliente.getEmail_cliente(), cliente.getEndereco_cliente(), cliente.getAtivo(), cliente.getId_cliente());
    }

    public void excluirCliente(Cliente cliente) {
        String sql = "DELETE FROM tb_clientes WHERE id_cliente = ?";
        this.save(sql, cliente.getId_cliente());
    }

    public Cliente buscarClientePorId(int id) {
        String sql = "SELECT * FROM tb_clientes WHERE id_cliente=?";
        return (Cliente) this.buscarPorId(sql, new ClienteRowMapper(), id);
    }

    public List<Cliente> buscarTodosClientes() {
        String sql = "SELECT * FROM tb_clientes WHERE ativo = true ORDER BY nome_cliente";
        return this.buscarTodos(sql, new ClienteRowMapper());
    }

    public List<Cliente> buscarTodos() {
        return buscarTodosClientes();
    }

    public static class ClienteRowMapper implements RowMapper<Cliente> {

        @Override
        public Cliente mapRow(ResultSet rs) throws SQLException {
            Cliente c = new Cliente();
            c.setId_cliente(rs.getInt("id_cliente"));
            c.setNome_cliente(rs.getString("nome_cliente"));
            c.setTelefone_cliente(rs.getString("telefone_cliente"));
            c.setEmail_cliente(rs.getString("email_cliente"));
            c.setEndereco_cliente(rs.getString("endereco_cliente"));
            c.setAtivo(rs.getBoolean("ativo"));
            return c;
        }
    }
}