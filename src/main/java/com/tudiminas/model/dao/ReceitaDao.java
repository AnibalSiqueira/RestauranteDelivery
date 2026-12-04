package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Receita;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ReceitaDao extends GenericDAO<Receita> {

  public void salvarReceita(Receita objReceita) {
    String sql = "INSERT INTO tb_receitas(id_produto, id_semi_produto, descricao_receita, porcoes) VALUES(?,?,?,?)";
    this.save(sql, 
        objReceita.getId_produto(), 
        objReceita.getId_semi_produto(), 
        objReceita.getDescricao_receita(), 
        objReceita.getPorcoes());
  }

  public void alterarReceita(Receita objReceita) {
    String sql = "UPDATE tb_receitas SET id_produto=?, id_semi_produto=?, descricao_receita=?, porcoes=? WHERE id_receita=?";
    this.save(sql, 
        objReceita.getId_produto(), 
        objReceita.getId_semi_produto(), 
        objReceita.getDescricao_receita(), 
        objReceita.getPorcoes(),
        objReceita.getId_receita());
  }

  public void excluirReceita(Receita objReceita) {
    String sql = "DELETE FROM tb_receitas WHERE id_receita = ?";
    this.save(sql, objReceita.getId_receita());
  }

  public Receita buscarReceitaPorId(int id) {
    String sql = "SELECT * FROM tb_receitas WHERE id_receita=?";
    return (Receita) this.buscarPorId(sql, new ReceitaRowMapper(), id);
  }

  public List<Receita> buscarTodasReceitas() {
    String sql = "SELECT * FROM tb_receitas";
    return this.buscarTodos(sql, new ReceitaRowMapper());
  }

  public static class ReceitaRowMapper implements RowMapper<Receita> {

    ProdutoDao pd = new ProdutoDao();
    SemiProdutoDao spd = new SemiProdutoDao();

    @Override
    public Receita mapRow(ResultSet rs) throws SQLException {
      Receita r = new Receita();

      r.setId_receita(rs.getInt("id_receita"));
      r.setId_produto(rs.getInt("id_produto"));
      r.setId_semi_produto(rs.getInt("id_semi_produto"));
      r.setDescricao_receita(rs.getString("descricao_receita"));
      r.setPorcoes(rs.getInt("porcoes"));
      
      if (rs.getInt("id_produto") != 0) {
        r.setProduto(pd.buscarProdutoPorId(rs.getInt("id_produto")));
      }
      if (rs.getInt("id_semi_produto") != 0) {
        r.setSemiProduto(spd.buscarSemiProdutoPorId(rs.getInt("id_semi_produto")));
      }

      return r;
    }
  }

}