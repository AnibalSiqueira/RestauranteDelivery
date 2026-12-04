package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Compra;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class CompraDao extends GenericDAO<Compra> {

  public void salvarCompra(Compra objCompra) {
    String sql = "INSERT INTO tb_compras(id_fornecedor, data_compra, valor_total, numero_nota_fiscal, status_compra) VALUES(?,?,?,?,?)";
    this.save(sql, objCompra.getFornecedor().getId_fornecedor(), objCompra.getData_compra(), objCompra.getValor_total(),
        objCompra.getNumero_nota_fiscal(), objCompra.getStatus_compra());
  }

  public void alterarCompra(Compra objCompra) {
    String sql = "UPDATE tb_compras SET id_fornecedor=?, data_compra=?, valor_total=?, numero_nota_fiscal=?, status_compra=? WHERE id_compra=?";
    this.save(sql, objCompra.getFornecedor().getId_fornecedor(), objCompra.getData_compra(), objCompra.getValor_total(),
        objCompra.getNumero_nota_fiscal(), objCompra.getStatus_compra(), objCompra.getId_compra());
  }

public void excluirCompra(Compra objCompra) {
    String sql = "DELETE FROM tb_compras WHERE id_compra = ?";
    this.save(sql, objCompra.getId_compra());
  }

  public Compra buscarCompraPorId(int id) {
    String sql = "SELECT * FROM tb_compras WHERE id_compra=?";
    return (Compra) this.buscarPorId(sql, new CompraRowMapper(), id);
  }

  public List<Compra> buscarTodasCompras() {
    String sql = "SELECT * FROM tb_compras";
    return this.buscarTodos(sql, new CompraRowMapper());
  }

  public List<Compra> buscarTodos() {
    return buscarTodasCompras();
  }

  public static class CompraRowMapper implements RowMapper<Compra> {

    FornecedorDao fd = new FornecedorDao();

    @Override
    public Compra mapRow(ResultSet rs) throws SQLException {
      Compra c = new Compra();

      c.setId_compra(rs.getInt("id_compra"));
      c.setFornecedor(fd.buscarFornecedorPorId(rs.getInt("id_fornecedor")));
      java.sql.Timestamp tsCompra = rs.getTimestamp("data_compra");
      c.setData_compra(tsCompra != null ? tsCompra.toLocalDateTime() : null);
      c.setValor_total(rs.getDouble("valor_total"));
      c.setNumero_nota_fiscal(rs.getString("numero_nota_fiscal"));
      c.setStatus_compra(rs.getString("status_compra"));

      return c;

    }
  }

}
