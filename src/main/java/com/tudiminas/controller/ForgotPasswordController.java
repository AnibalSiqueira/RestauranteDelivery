package com.tudiminas.controller;

import com.tudiminas.model.dao.PasswordResetTokenDao;
import com.tudiminas.model.dao.UsuarioDao;
import com.tudiminas.model.entity.PasswordResetToken;
import com.tudiminas.model.entity.Usuario;
import com.tudiminas.service.EmailService;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.UUID;

@WebServlet(WebConstant.BASE_PATH + "/ForgotPasswordController")
public class ForgotPasswordController extends HttpServlet {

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
        rq.getRequestDispatcher("/forgot-password.jsp").forward(rq, rp);
    }

    @Override
    protected void doPost(HttpServletRequest rq, HttpServletResponse rp)
        throws ServletException, IOException {

        String email = rq.getParameter("email");

        // Mensagem genérica para evitar enumeração de e-mails
        rq.setAttribute("mensagem",
            "Se existir uma conta ativa com este e-mail, um link de recuperação foi enviado.");

        if (email == null || email.isEmpty()) {
            rq.getRequestDispatcher("/forgot-password.jsp").forward(rq, rp);
            return;
        }

        Usuario usuario = usuarioDao.buscarUsuarioPorEmail(email);

        if (usuario != null && Boolean.TRUE.equals(usuario.getAtivo())) {
            // Invalidar tokens anteriores não usados deste usuário
            tokenDao.invalidarTodosNaoUsadosPorUsuario(usuario.getId_usuario());

            String token = UUID.randomUUID().toString();
            PasswordResetToken passwordToken = new PasswordResetToken();
            passwordToken.setId_usuario(usuario.getId_usuario());
            passwordToken.setToken(token);
            passwordToken.setExpiracao(LocalDateTime.now().plusHours(1));
            passwordToken.setUsado(false);
            tokenDao.salvarToken(passwordToken);

            // --- ENVIO DE E-MAIL (simulado para projeto escolar) ---
            String resetUrl = rq.getContextPath()
                + WebConstant.BASE_PATH + "/ResetPasswordController?token=" + token;
            EmailService.enviarRecuperacaoSenha(email, resetUrl);
            System.out.println("[RECUPERAÇÃO DE SENHA] Link gerado: " + resetUrl);
        }

        rq.getRequestDispatcher("/forgot-password.jsp").forward(rq, rp);
    }
}
