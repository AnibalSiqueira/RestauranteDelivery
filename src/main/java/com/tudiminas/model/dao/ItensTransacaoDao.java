package com.tudiminas.model.dao;

import com.tudiminas.model.entity.ItensTransacao;
import com.tudiminas.model.entity.Produto;
import com.tudiminas.model.entity.Ingrediente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ItensTransacaoDao extends GenericDAO<ItensTransacao> {

    private ProdutoDao produtoDao = new ProdutoDao();
    private IngredienteDao ingredienteDao = new IngredienteDao();

    public void salvarItemTransacao(ItensTransacao item) {
        String sql = "INSERT INTO tb_itens_transacao(id_transacao, id_produto_ingrediente, tipo_item, quantidade, unidade_medida, preco_unitario) VALUES(?,?,?,?,?,?)";
        this.save(sql, item.getId_transacao(), item.getId_produto_ingrediente(), item.getTipo_item(), item.getQuantidade(), item.getUnidade_medida(), item.getPreco_unitario());
    }

    public void alterarItemTransacao(ItensTransacao item) {
        String sql = "UPDATE tb_itens_transacao SET id_transacao=?, id_produto_ingrediente=?, tipo_item=?, quantidade=?, unidade_medida=?, preco_unitario=? WHERE id_item_transacao=?";
        this.save(sql, item.getId_transacao(), item.getId_produto_ingrediente(), item.getTipo_item(), item.getQuantidade(), item.getUnidade_medida(), item.getPreco_unitario(), item.getId_item_transacao());
    }

    public void excluirItemTransacao(ItensTransacao item) {
        String sql = "DELETE FROM tb_itens_transacao WHERE id_item_transacao = ?";
        this.save(sql, item.getId_item_transacao());
    }

    public void excluirItensPorTransacao(int idTransacao) {
        String sql = "DELETE FROM tb_itens_transacao WHERE id_transacao = ?";
        this.save(sql, idTransacao);
    }

    public List<ItensTransacao> buscarItensPorTransacao(int idTransacao) {
        String sql = "SELECT * FROM tb_itens_transacao WHERE id_transacao=?";
        return this.buscarTodos(sql, new ItensTransacaoRowMapper(), idTransacao);
    }

    public static class ItensTransacaoRowMapper implements RowMapper<ItensTransacao> {

        private ProdutoDao produtoDao = new ProdutoDao();
        private IngredienteDao ingredienteDao = new IngredienteDao();

        @Override
        public ItensTransacao mapRow(ResultSet rs) throws SQLException {
            ItensTransacao item = new ItensTransacao();

            item.setId_item_transacao(rs.getInt("id_item_transacao"));
            item.setId_transacao(rs.getInt("id_transacao"));
            item.setId_produto_ingrediente(rs.getInt("id_produto_ingrediente"));
            item.setTipo_item(rs.getString("tipo_item"));
            item.setQuantidade(rs.getDouble("quantidade"));
            item.setUnidade_medida(rs.getString("unidade_medida"));
            item.setPreco_unitario(rs.getDouble("preco_unitario"));

            if (item.isTipoProduto()) {
                item.setProduto(produtoDao.buscarProdutoPorId(rs.getInt("id_produto_ingrediente")));
            } else if (item.isTipoIngrediente()) {
                item.setIngrediente(ingredienteDao.buscarIngredientePorId(rs.getInt("id_produto_ingrediente")));
            }

            return item;
        }
    }
}
