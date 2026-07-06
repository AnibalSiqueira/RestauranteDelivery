package com.tudiminas.model.dao;

import com.tudiminas.model.entity.SemiProduto;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class SemiProdutoDao extends GenericDAO<SemiProduto> {
    public void salvarSemiProduto(SemiProduto objSemiProduto) {
        String sql = "INSERT INTO tb_semi_produtos(nome_semi_produto, descricao_semi_produto, unidade_medida, estoque_atual, custo_producao) VALUES(?,?,?,?,?)";
        this.save(sql, objSemiProduto.getNome_semi_produto(),objSemiProduto.getDescricao_semi_produto(),objSemiProduto.getUnidade_medida(),objSemiProduto.getEstoque_atual(),objSemiProduto.getCusto_producao());
    }

    public void alterarSemiProduto(SemiProduto objSemiProduto) {
        String sql = "UPDATE tb_semi_produtos SET nome_semi_produto=?, descricao_semi_produto=?, unidade_medida=?, estoque_atual=?, custo_producao=? WHERE id_semi_produto=?";
        this.save(sql, objSemiProduto.getNome_semi_produto(),objSemiProduto.getDescricao_semi_produto(),objSemiProduto.getUnidade_medida(),objSemiProduto.getEstoque_atual(), objSemiProduto.getCusto_producao(),objSemiProduto.getId_semi_produto());
    }

    public void excluirSemiProduto(SemiProduto objSemiProduto) {
        String sql = "DELETE FROM tb_semi_produtos WHERE id_semi_produto=?";
        this.save(sql, objSemiProduto.getId_semi_produto());
    }

    public SemiProduto buscarSemiProdutoPorId(int id) {
        String sql = "SELECT * FROM tb_semi_produtos WHERE id_semi_produto=?";
        return (SemiProduto) this.buscarPorId(sql, new SemiProdutoRowMapper(), id);
    }

    public List<SemiProduto> buscarTodosSemiProdutos() {
        String sql = "SELECT * FROM tb_semi_produtos";
        return this.buscarTodos(sql, new SemiProdutoRowMapper());
    }

    public List<SemiProduto> buscarTodos() {
        return buscarTodosSemiProdutos();
    }

    public static class SemiProdutoRowMapper implements RowMapper<SemiProduto> {
        @Override
        public SemiProduto mapRow(ResultSet rs) throws SQLException {
            SemiProduto sp = new SemiProduto();

            sp.setId_semi_produto(rs.getInt("id_semi_produto"));
            sp.setNome_semi_produto(rs.getString("nome_semi_produto"));
            sp.setDescricao_semi_produto(rs.getString("descricao_semi_produto"));
            sp.setUnidade_medida(rs.getString("unidade_medida"));
            sp.setEstoque_atual(rs.getDouble("estoque_atual"));
            sp.setCusto_producao(rs.getDouble("custo_producao"));

            return sp;
        }
    }
}
