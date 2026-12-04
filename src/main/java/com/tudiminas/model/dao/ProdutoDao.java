package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Produto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ProdutoDao extends GenericDAO<Produto>{

    public void salvarProduto(Produto objProduto) {
        String sql = "INSERT INTO tb_produtos(nome_produto, descricao_produto, categoria_produto, preco_venda, custo_produto, disponivel) VALUES(?,?,?,?,?,?)";
        this.save(sql, objProduto.getNome_produto(),objProduto.getDescricao_produto(),objProduto.getCategoria_produto(),objProduto.getPreco_venda(),objProduto.getCusto_produto(),objProduto.getDisponivel());
    }

    public void alterarProduto(Produto objProduto) {
        String sql = "UPDATE tb_produtos SET nome_produto=?, descricao_produto=?, categoria_produto=?, preco_venda=?, custo_produto=?, disponivel=? WHERE id_produto=?";
        this.save(sql, objProduto.getNome_produto(),objProduto.getDescricao_produto(),objProduto.getCategoria_produto(),objProduto.getPreco_venda(),objProduto.getCusto_produto(),objProduto.getDisponivel(), objProduto.getId_produto());
    }

    public void excluirProduto(Produto objProduto) {
        String sql = "DELETE FROM tb_produtos WHERE id_produto=?";
        this.save(sql, objProduto.getId_produto());
    }

    public Produto buscarProdutoPorId(int id) {
        String sql = "SELECT * FROM tb_produtos WHERE id_produto=?";
        return (Produto) this.buscarPorId(sql, new ProdutoRowMapper(), id);
    }

    public List<Produto> buscarTodosProdutos() {
        String sql = "SELECT * FROM tb_produtos";
        return this.buscarTodos(sql, new ProdutoRowMapper());
    }

    public List<Produto> buscarTodos() {
        return buscarTodosProdutos();
    }

    public static class ProdutoRowMapper implements RowMapper<Produto> {

        @Override
        public Produto mapRow(ResultSet rs) throws SQLException {
            Produto p = new Produto();

            p.setId_produto(rs.getInt("id_produto"));
            p.setNome_produto(rs.getString("nome_produto"));
            p.setDescricao_produto(rs.getString("descricao_produto"));
            p.setCategoria_produto(rs.getString("categoria_produto"));
            p.setPreco_venda(rs.getDouble("preco_venda"));
            p.setCusto_produto(rs.getDouble("custo_produto"));
            p.setDisponivel(rs.getBoolean("disponivel"));

            return p;
        }

    }

}
