package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Ingrediente;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class IngredienteDao extends GenericDAO<Ingrediente> {

    public void salvarIngrediente(Ingrediente objIngrediente) {
        String sql = "INSERT INTO tb_ingrediente(nome_ingrediente, unidade_ingrediente, estoque_atual, estoque_minimo, custo_unitario) VALUES(?,?,?,?,?)";
        this.save(sql, new Object[]{objIngrediente.getNome_ingredienet(),objIngrediente.getUnidade_medida(),objIngrediente.getEstoque_atual(),objIngrediente.getEstoque_minimo(),objIngrediente.getCusto_unitario()});
    }

    public void alterarIngrediente(Ingrediente objIngrediente) {
        String sql = "UPDATE tb_ingrediente SET nome_ingrediente=?, unidade_ingrediente=?, estoque_atual=?, estoque_minimo=?, custo_unitario=? WHERE id_ingrediente=?";
        this.save(sql, new Object[]{objIngrediente.getNome_ingredienet(),objIngrediente.getUnidade_medida(),objIngrediente.getEstoque_atual(),objIngrediente.getEstoque_minimo(),objIngrediente.getCusto_unitario(),objIngrediente.getId_ingrediente()});

    }

    public void excluirIngrediente(Ingrediente objIngrediente) {
        String sql = "DELETE FROM tb_ingrediente WHERE id_ingrediente=?";
        this.save(sql, new Object[]{objIngrediente.getId_ingrediente()});
    }

    public Ingrediente buscarIngredientePorId(int id) {
        String sql = "SELECT * FROM tb_ingrediente WHERE id_ingrediente=?";
        return (Ingrediente) this.buscarPorId(sql, new IngredienteRowMapper(), new Object[]{id});
    }

    public List<Ingrediente> buscarTodosIngredientes() {
        String sql = "SELECT * FROM tb_ingrediente";
        return this.buscarTodos(sql, new IngredienteRowMapper());
    }

    public static class IngredienteRowMapper implements RowMapper<Ingrediente> {
        @Override
        public Ingrediente mapRow(ResultSet rs) throws SQLException {
            Ingrediente i = new Ingrediente();

            i.setId_ingrediente(rs.getInt("id_ingrediente"));
            i.setNome_ingredienet(rs.getString("nome_ingrediente"));
            i.setUnidade_medida(rs.getString("unidade_medida"));
            i.setEstoque_atual(rs.getDouble("estoque_atual"));
            i.setEstoque_minimo(rs.getDouble("estoque_minimo"));
            i.setCusto_unitario(rs.getDouble("custo_unitario"));

            return i;
        }
    }
}