package com.tudiminas.model.dao;

import com.tudiminas.model.entity.Usuario;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class UsuarioDao extends GenericDAO<Usuario> {

    public void salvarUsuario(Usuario usuario) {
        String sql = "INSERT INTO tb_usuarios(nome_usuario, email_usuario, senha_hash, papel, ativo) VALUES(?,?,?,?,?)";
        this.save(sql, usuario.getNome_usuario(), usuario.getEmail_usuario(),
            usuario.getSenha(), usuario.getPapel(), usuario.getAtivo());
    }

    public void alterarUsuario(Usuario usuario) {
        String sql = "UPDATE tb_usuarios SET nome_usuario=?, email_usuario=?, papel=?, ativo=? WHERE id_usuario=?";
        this.save(sql, usuario.getNome_usuario(), usuario.getEmail_usuario(),
            usuario.getPapel(), usuario.getAtivo(), usuario.getId_usuario());
    }

    public void alterarSenha(Integer idUsuario, String senhaHash) {
        String sql = "UPDATE tb_usuarios SET senha_hash=? WHERE id_usuario=?";
        this.save(sql, senhaHash, idUsuario);
    }

    public void excluirUsuario(Usuario usuario) {
        String sql = "DELETE FROM tb_usuarios WHERE id_usuario=?";
        this.save(sql, usuario.getId_usuario());
    }

    public Usuario buscarUsuarioPorId(int id) {
        String sql = "SELECT * FROM tb_usuarios WHERE id_usuario=?";
        return (Usuario) this.buscarPorId(sql, new UsuarioRowMapper(), id);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        String sql = "SELECT * FROM tb_usuarios WHERE email_usuario=?";
        return (Usuario) this.buscarPorId(sql, new UsuarioRowMapper(), email);
    }

    public boolean emailExiste(String email) {
        return buscarUsuarioPorEmail(email) != null;
    }

    public List<Usuario> buscarTodosUsuarios() {
        String sql = "SELECT * FROM tb_usuarios ORDER BY nome_usuario";
        return this.buscarTodos(sql, new UsuarioRowMapper());
    }

    public static class UsuarioRowMapper implements RowMapper<Usuario> {

        @Override
        public Usuario mapRow(ResultSet rs) throws SQLException {
            Usuario u = new Usuario();

            u.setId_usuario(rs.getInt("id_usuario"));
            u.setNome_usuario(rs.getString("nome_usuario"));
            u.setEmail_usuario(rs.getString("email_usuario"));
            u.setSenha(rs.getString("senha_hash"));
            u.setPapel(rs.getString("papel"));
            u.setAtivo(rs.getBoolean("ativo"));

            java.sql.Timestamp ts = rs.getTimestamp("criado_em");
            u.setCriado_em(ts != null ? ts.toLocalDateTime() : null);

            return u;
        }
    }
}
