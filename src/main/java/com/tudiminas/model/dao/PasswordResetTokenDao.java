package com.tudiminas.model.dao;

import com.tudiminas.model.entity.PasswordResetToken;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;

public class PasswordResetTokenDao extends GenericDAO<PasswordResetToken> {

    public void salvarToken(PasswordResetToken token) {
        String sql = "INSERT INTO tb_password_reset_tokens(id_usuario, token, expiracao, usado) VALUES(?,?,?,?)";
        this.save(sql, token.getId_usuario(), token.getToken(),
            token.getExpiracao(), token.getUsado());
    }

    public PasswordResetToken buscarTokenPorValor(String token) {
        String sql = "SELECT * FROM tb_password_reset_tokens WHERE token=?";
        return (PasswordResetToken) this.buscarPorId(sql, new TokenRowMapper(), token);
    }

    public void invalidarToken(Integer idToken) {
        String sql = "UPDATE tb_password_reset_tokens SET usado=1 WHERE id_token=?";
        this.save(sql, idToken);
    }

    public void invalidarTodosNaoUsadosPorUsuario(Integer idUsuario) {
        String sql = "UPDATE tb_password_reset_tokens SET usado=1 WHERE id_usuario=? AND usado=0";
        this.save(sql, idUsuario);
    }

    public void deletarExpiredos() {
        String sql = "DELETE FROM tb_password_reset_tokens WHERE expiracao < ?";
        this.save(sql, LocalDateTime.now());
    }

    public static class TokenRowMapper implements RowMapper<PasswordResetToken> {

        @Override
        public PasswordResetToken mapRow(ResultSet rs) throws SQLException {
            PasswordResetToken t = new PasswordResetToken();

            t.setId_token(rs.getInt("id_token"));
            t.setId_usuario(rs.getInt("id_usuario"));
            t.setToken(rs.getString("token"));

            java.sql.Timestamp ts = rs.getTimestamp("expiracao");
            t.setExpiracao(ts != null ? ts.toLocalDateTime() : null);
            t.setUsado(rs.getBoolean("usado"));

            return t;
        }
    }
}
