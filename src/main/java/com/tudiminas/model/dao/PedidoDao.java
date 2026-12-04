package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Pedido;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class PedidoDao extends GenericDAO<Pedido> {

    public void salvarPedido(Pedido objPedido) {
        String sql = "INSERT INTO tb_pedidos(data_hora_pedido, nome_cliente, telefone_cliente, endereco_entrega, status_pedido, valor_total, forma_pagamento, observacao) VALUES(?,?,?,?,?,?,?,?)";
        this.save(sql, objPedido.getData_hora_pedido(), objPedido.getNome_cliente(), objPedido.getTelefone_cliente(),
            objPedido.getEndereco_entrega(), objPedido.getStatus_pedido(), objPedido.getValor_total(),
            objPedido.getForma_pagamento(), objPedido.getObservacao());
    }

    public void alterarPedido(Pedido objPedido) {
        String sql = "UPDATE tb_pedidos SET data_hora_pedido=?, nome_cliente=?, telefone_cliente=?, endereco_entrega=?, status_pedido=?, valor_total=?, forma_pagamento=?, observacao=? WHERE id_pedido=?";
        this.save(sql, objPedido.getData_hora_pedido(), objPedido.getNome_cliente(), objPedido.getTelefone_cliente(),
            objPedido.getEndereco_entrega(), objPedido.getStatus_pedido(), objPedido.getValor_total(),
            objPedido.getForma_pagamento(), objPedido.getObservacao(), objPedido.getId_pedido());
    }

    public void excluirPedido(Pedido objPedido) {
        String sql = "DELETE FROM tb_pedidos WHERE id_pedido=?";
        this.save(sql, objPedido.getId_pedido());
    }

    public Pedido buscarPedidoPorId(int id) {
        String sql = "SELECT * FROM tb_pedidos WHERE id_pedido=?";
        return (Pedido) this.buscarPorId(sql, new PedidoRowMapper(), id);
    }

    public List<Pedido> buscarTodosPedidos() {
        String sql = "SELECT * FROM tb_pedidos";
        return this.buscarTodos(sql, new PedidoRowMapper());
    }

    public List<Pedido> buscarTodos() {
        return buscarTodosPedidos();
    }

    public static class PedidoRowMapper implements RowMapper<Pedido> {
        @Override
        public Pedido mapRow(ResultSet rs) throws SQLException {
            Pedido p = new Pedido();

            p.setId_pedido(rs.getInt("id_pedido"));
            java.sql.Timestamp tsPedido = rs.getTimestamp("data_hora_pedido");
            p.setData_hora_pedido(tsPedido != null ? tsPedido.toLocalDateTime() : null);
            p.setNome_cliente(rs.getString("nome_cliente"));
            p.setTelefone_cliente(rs.getString("telefone_cliente"));
            p.setEndereco_entrega(rs.getString("endereco_entrega"));
            p.setStatus_pedido(rs.getString("status_pedido"));
            p.setValor_total(rs.getDouble("valor_total"));
            p.setForma_pagamento(rs.getString("forma_pagamento"));
            p.setObservacao(rs.getString("observacao"));

            return p;
        }
    }
}
