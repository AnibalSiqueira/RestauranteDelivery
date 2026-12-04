package com.tudiminas.model.dao;

import com.tudiminas.model.entity.ReceitaIngrediente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ReceitaIngredienteDao extends GenericDAO<ReceitaIngrediente> {

  public void salvarReceitaIngrediente(ReceitaIngrediente objReceitaIngrediente) {
    String sql = "INSERT INTO tb_receitas_ingredientes(id_receita, id_ingrediente, id_semi_produto, quantidade, unidade_medida) VALUES(?,?,?,?,?)";
    this.save(sql, 
        objReceitaIngrediente.getId_receita(), 
        objReceitaIngrediente.getId_ingrediente(), 
        objReceitaIngrediente.getId_semi_produto(), 
        objReceitaIngrediente.getQuantidade(), 
        objReceitaIngrediente.getUnidade_medida());
  }

  public void alterarReceitaIngrediente(ReceitaIngrediente objReceitaIngrediente) {
    String sql = "UPDATE tb_receitas_ingredientes SET id_receita=?, id_ingrediente=?, id_semi_produto=?, quantidade=?, unidade_medida=? WHERE id_receita_ingrediente=?";
    this.save(sql, 
        objReceitaIngrediente.getId_receita(), 
        objReceitaIngrediente.getId_ingrediente(), 
        objReceitaIngrediente.getId_semi_produto(), 
        objReceitaIngrediente.getQuantidade(), 
        objReceitaIngrediente.getUnidade_medida(),
        objReceitaIngrediente.getId_receita_ingrediente());
  }

  public void excluirReceitaIngrediente(ReceitaIngrediente objReceitaIngrediente) {
    String sql = "DELETE FROM tb_receitas_ingredientes WHERE id_receita_ingrediente = ?";
    this.save(sql, objReceitaIngrediente.getId_receita_ingrediente());
  }

  public ReceitaIngrediente buscarReceitaIngredientePorId(int id) {
    String sql = "SELECT * FROM tb_receitas_ingredientes WHERE id_receita_ingrediente=?";
    return (ReceitaIngrediente) this.buscarPorId(sql, new ReceitaIngredienteRowMapper(), id);
  }

  public List<ReceitaIngrediente> buscarTodosReceitaIngredientes() {
    String sql = "SELECT * FROM tb_receitas_ingredientes";
    return this.buscarTodos(sql, new ReceitaIngredienteRowMapper());
  }

  public List<ReceitaIngrediente> buscarPorReceita(int idReceita) {
    String sql = "SELECT * FROM tb_receitas_ingredientes WHERE id_receita=?";
    return this.buscarTodos(sql, new ReceitaIngredienteRowMapper(), idReceita);
  }

  public static class ReceitaIngredienteRowMapper implements RowMapper<ReceitaIngrediente> {
    ReceitaDao rd = new ReceitaDao();
    IngredienteDao id = new IngredienteDao();
    SemiProdutoDao spd = new SemiProdutoDao();

    @Override
    public ReceitaIngrediente mapRow(ResultSet rs) throws SQLException {
      ReceitaIngrediente ri = new ReceitaIngrediente();

      ri.setId_receita_ingrediente(rs.getInt("id_receita_ingrediente"));
      ri.setId_receita(rs.getInt("id_receita"));
      ri.setId_ingrediente(rs.getInt("id_ingrediente"));
      ri.setId_semi_produto(rs.getInt("id_semi_produto"));
      ri.setQuantidade(rs.getDouble("quantidade"));
      ri.setUnidade_medida(rs.getString("unidade_medida"));
      
      if (rs.getInt("id_receita") != 0) {
        ri.setReceita(rd.buscarReceitaPorId(rs.getInt("id_receita")));
      }
      if (rs.getInt("id_ingrediente") != 0) {
        ri.setIngrediente(id.buscarIngredientePorId(rs.getInt("id_ingrediente")));
      }
      if (rs.getInt("id_semi_produto") != 0) {
        ri.setSemiProduto(spd.buscarSemiProdutoPorId(rs.getInt("id_semi_produto")));
      }

      return ri;
    }
  }

}