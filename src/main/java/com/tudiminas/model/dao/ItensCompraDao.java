package com.tudiminas.model.dao;

import com.tudiminas.model.entity.ItensCompra;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class ItensCompraDao extends  GenericDAO<ItensCompra>{

    public void salvarItemCompra(ItensCompra objItensCompra) {
        String sql = "INSERT INTO tb_itens_compra(id_compra, id_ingrediente, quantidade, unidade_medida, preco_unitario) VALUES(?,?,?,?,?)";
        this.save(sql, objItensCompra.getId_compra(),objItensCompra.getId_ingrediente(),objItensCompra.getQuantidade(),objItensCompra.getUnidade_medida(), objItensCompra.getPreco_unitario());
    }

    

}
