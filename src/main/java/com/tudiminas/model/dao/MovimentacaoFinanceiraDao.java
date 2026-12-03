package com.tudiminas.model.dao;

import com.tudiminas.model.entity.MovimentacaoFinanceira;
import com.tudiminas.model.entity.TransacaoComercial;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class MovimentacaoFinanceiraDao extends GenericDAO<MovimentacaoFinanceira> {

    private TransacaoComercialDao transacaoDao = new TransacaoComercialDao();

    public void salvarMovimentacao(MovimentacaoFinanceira objMovimentacao) {
        Integer idTransacao = objMovimentacao.getTransacao() != null ? objMovimentacao.getTransacao().getId_transacao() : null;
        String sql = "INSERT INTO tb_movimentacao_financeira(data_hora_movimentacao, tipo_movimentacao, valor, descricao, id_transacao, forma_pagamento) VALUES(?,?,?,?,?,?)";
        this.save(sql, objMovimentacao.getData_hora_movimentacao(), objMovimentacao.getTipo_movimentacao(),
            objMovimentacao.getValor(), objMovimentacao.getDescricao(), idTransacao, objMovimentacao.getForma_pagamento());
    }

    public void alterarMovimentacao(MovimentacaoFinanceira objMovimentacao) {
        Integer idTransacao = objMovimentacao.getTransacao() != null ? objMovimentacao.getTransacao().getId_transacao() : null;
        String sql = "UPDATE tb_movimentacao_financeira SET data_hora_movimentacao=?, tipo_movimentacao=?, valor=?, descricao=?, id_transacao=?, forma_pagamento=? WHERE id_movimentacao=?";
        this.save(sql, objMovimentacao.getData_hora_movimentacao(), objMovimentacao.getTipo_movimentacao(),
            objMovimentacao.getValor(), objMovimentacao.getDescricao(), idTransacao, objMovimentacao.getForma_pagamento(),
            objMovimentacao.getId_movimentacao());
    }

    public void excluirMovimentacao(MovimentacaoFinanceira objMovimentacao) {
        String sql = "DELETE FROM tb_movimentacao_financeira WHERE id_movimentacao=?";
        this.save(sql, objMovimentacao.getId_movimentacao());
    }

    public MovimentacaoFinanceira buscarMovimentacaoPorId(int id) {
        String sql = "SELECT * FROM tb_movimentacao_financeira WHERE id_movimentacao=?";
        return (MovimentacaoFinanceira) this.buscarPorId(sql, new MovimentacaoRowMapper(), id);
    }

    public List<MovimentacaoFinanceira> buscarTodasMovimentacoes() {
        String sql = "SELECT * FROM tb_movimentacao_financeira";
        return this.buscarTodos(sql, new MovimentacaoRowMapper());
    }

    public static class MovimentacaoRowMapper implements RowMapper<MovimentacaoFinanceira> {
        private TransacaoComercialDao transacaoDao = new TransacaoComercialDao();

        @Override
        public MovimentacaoFinanceira mapRow(ResultSet rs) throws SQLException {
            MovimentacaoFinanceira mf = new MovimentacaoFinanceira();

            mf.setId_movimentacao(rs.getInt("id_movimentacao"));
            java.sql.Timestamp tsMov = rs.getTimestamp("data_hora_movimentacao");
            mf.setData_hora_movimentacao(tsMov != null ? tsMov.toLocalDateTime() : null);
            mf.setTipo_movimentacao(rs.getString("tipo_movimentacao"));
            mf.setValor(rs.getDouble("valor"));
            mf.setDescricao(rs.getString("descricao"));
            mf.setForma_pagamento(rs.getString("forma_pagamento"));

            int idTransacao = rs.getInt("id_transacao");
            if (idTransacao > 0) {
                TransacaoComercial tc = transacaoDao.buscarTransacaoPorId(idTransacao);
                mf.setTransacao(tc);
            }

            return mf;
        }
    }
}