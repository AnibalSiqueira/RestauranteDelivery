package com.tudiminas.controller;

import com.tudiminas.model.dao.PasswordResetTokenDao;
import com.tudiminas.model.dao.UsuarioDao;
import com.tudiminas.model.entity.PasswordResetToken;
import com.tudiminas.model.entity.Usuario;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(WebConstant.BASE_PATH + "/ResetPasswordController")
public class ResetPasswordController extends HttpServlet {

    private UsuarioDao usuarioDao;
    private PasswordResetTokenDao tokenDao;

    @Override
    public void init() throws ServletException {
        this.usuarioDao = new UsuarioDao();
        this.tokenDao = new PasswordResetTokenDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp)
        throws ServletException, IOException {

        String token = rq.getParameter("token");

        if (token == null || token.isEmpty()) {
            rq.setAttribute("erro", "Token de recuperação não informado.");
            rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
            return;
        }

        PasswordResetToken passwordToken = tokenDao.buscarTokenPorValor(token);

        if (passwordToken == null || !passwordToken.isValido()) {
            rq.setAttribute("erro", "Token inválido, expirado ou já utilizado.");
            rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
            return;
        }

        rq.setAttribute("token", token);
        rq.getRequestDispatcher("/reset-password.jsp").forward(rq, rp);
    }

    @Override
    protected void doPost(HttpServletRequest rq, HttpServletResponse rp)
        throws ServletException, IOException {

        String token = rq.getParameter("token");
        String senha = rq.getParameter("senha");
        String confirmarSenha = rq.getParameter("confirmarSenha");

        if (token == null || token.isEmpty()) {
            rq.setAttribute("erro", "Token de recuperação não informado.");
            rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
            return;
        }

        if (senha == null || senha.isEmpty() || !senha.equals(confirmarSenha)) {
            rq.setAttribute("token", token);
            rq.setAttribute("erro", "Preencha a senha e a confirmação corretamente.");
            rq.getRequestDispatcher("/reset-password.jsp").forward(rq, rp);
            return;
        }

        PasswordResetToken passwordToken = tokenDao.buscarTokenPorValor(token);

        if (passwordToken == null || !passwordToken.isValido()) {
            rq.setAttribute("erro", "Token inválido, expirado ou já utilizado.");
            rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
            return;
        }

        Usuario usuario = usuarioDao.buscarUsuarioPorId(passwordToken.getId_usuario());
        if (usuario == null) {
            rq.setAttribute("erro", "Usuário associado ao token não encontrado.");
            rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
            return;
        }

        // Atualiza a senha com hash BCrypt
        usuarioDao.alterarSenha(usuario.getId_usuario(), BCrypt.hashpw(senha, BCrypt.gensalt()));

        // Invalida o token utilizado e todos os demais não usados do usuário
        tokenDao.invalidarToken(passwordToken.getId_token());
        tokenDao.invalidarTodosNaoUsadosPorUsuario(usuario.getId_usuario());

        rq.setAttribute("sucesso", "Senha alterada com sucesso! Faça login com a nova senha.");
        rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
    }
}
