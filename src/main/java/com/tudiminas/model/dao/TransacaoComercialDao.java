package com.tudiminas.model.dao;

import com.tudiminas.model.entity.TransacaoComercial;
import com.tudiminas.model.entity.ItensTransacao;
import com.tudiminas.model.entity.Fornecedor;
import com.tudiminas.model.entity.Produto;
import com.tudiminas.model.entity.Ingrediente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TransacaoComercialDao extends GenericDAO<TransacaoComercial> {

    private FornecedorDao fornecedorDao = new FornecedorDao();
    private ProdutoDao produtoDao = new ProdutoDao();
    private IngredienteDao ingredienteDao = new IngredienteDao();
    private ItensTransacaoDao itensTransacaoDao = new ItensTransacaoDao();

    public int salvarTransacao(TransacaoComercial transacao) {
        String sql = "INSERT INTO tb_transacoes_comerciais(tipo_transacao, id_parte_relacionada, data_transacao, valor_total, numero_documento, status_transacao, forma_pagamento, observacao) VALUES(?,?,?,?,?,?,?,?)";
        int generatedId = this.save(sql, transacao.getTipo_transacao(), transacao.getId_parte_relacionada(), transacao.getData_transacao(), transacao.getValor_total(), transacao.getNumero_documento(), transacao.getStatus_transacao(), transacao.getForma_pagamento(), transacao.getObservacao());
        transacao.setId_transacao(generatedId);
        return generatedId;
    }

    public void alterarTransacao(TransacaoComercial transacao) {
        String sql = "UPDATE tb_transacoes_comerciais SET tipo_transacao=?, id_parte_relacionada=?, data_transacao=?, valor_total=?, numero_documento=?, status_transacao=?, forma_pagamento=?, observacao=? WHERE id_transacao=?";
        this.save(sql, transacao.getTipo_transacao(), transacao.getId_parte_relacionada(), transacao.getData_transacao(), transacao.getValor_total(), transacao.getNumero_documento(), transacao.getStatus_transacao(), transacao.getForma_pagamento(), transacao.getObservacao(), transacao.getId_transacao());
    }

    public void excluirTransacao(TransacaoComercial transacao) {
        String sql = "DELETE FROM tb_transacoes_comerciais WHERE id_transacao = ?";
        this.save(sql, transacao.getId_transacao());
    }

    public TransacaoComercial buscarTransacaoPorId(int id) {
        String sql = "SELECT * FROM tb_transacoes_comerciais WHERE id_transacao=?";
        return (TransacaoComercial) this.buscarPorId(sql, new TransacaoComercialRowMapper(), id);
    }

    public List<TransacaoComercial> buscarTodasTransacoes() {
        String sql = "SELECT * FROM tb_transacoes_comerciais ORDER BY data_transacao DESC";
        return this.buscarTodos(sql, new TransacaoComercialRowMapper());
    }

    public List<TransacaoComercial> buscarPorTipo(String tipo) {
        String sql = "SELECT * FROM tb_transacoes_comerciais WHERE tipo_transacao=? ORDER BY data_transacao DESC";
        return this.buscarTodos(sql, new TransacaoComercialRowMapper(), tipo);
    }

    public List<TransacaoComercial> buscarTodos() {
        return buscarTodasTransacoes();
    }

    public static class TransacaoComercialRowMapper implements RowMapper<TransacaoComercial> {

        private FornecedorDao fornecedorDao = new FornecedorDao();
        private ItensTransacaoDao itensTransacaoDao = new ItensTransacaoDao();

        @Override
        public TransacaoComercial mapRow(ResultSet rs) throws SQLException {
            TransacaoComercial t = new TransacaoComercial();

            t.setId_transacao(rs.getInt("id_transacao"));
            t.setTipo_transacao(rs.getString("tipo_transacao"));
            int idParteRelacionada = rs.getInt("id_parte_relacionada");
            if (rs.wasNull()) {
                t.setId_parte_relacionada(null);
            } else {
                t.setId_parte_relacionada(Integer.valueOf(idParteRelacionada));
            }
            java.sql.Timestamp tsTrans = rs.getTimestamp("data_transacao");
            t.setData_transacao(tsTrans != null ? tsTrans.toLocalDateTime() : null);
            t.setValor_total(rs.getDouble("valor_total"));
            t.setNumero_documento(rs.getString("numero_documento"));
            t.setStatus_transacao(rs.getString("status_transacao"));
            t.setForma_pagamento(rs.getString("forma_pagamento"));
            t.setObservacao(rs.getString("observacao"));

            if (t.isCompra()) {
                t.setFornecedor(fornecedorDao.buscarFornecedorPorId(rs.getInt("id_parte_relacionada")));
            }

            t.setItens(itensTransacaoDao.buscarItensPorTransacao(t.getId_transacao()));

            return t;
        }
    }
}
