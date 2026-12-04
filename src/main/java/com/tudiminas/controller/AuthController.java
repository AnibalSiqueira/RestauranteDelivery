package com.tudiminas.controller;

import com.tudiminas.model.dao.UsuarioDao;
import com.tudiminas.model.entity.Usuario;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import org.mindrot.jbcrypt.BCrypt;

@WebServlet(WebConstant.BASE_PATH + "/AuthController")
public class AuthController extends HttpServlet {

    private UsuarioDao usuarioDao;

    @Override
    public void init() throws ServletException {
        this.usuarioDao = new UsuarioDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp)
        throws ServletException, IOException {

        String opcao = rq.getParameter("opcao");
        if (opcao == null || opcao.isEmpty()) {
            opcao = "login";
        }

        switch (opcao) {
            case "login":
                rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
                break;
            case "register":
                rq.getRequestDispatcher("/register.jsp").forward(rq, rp);
                break;
            case "logout":
                logout(rq, rp);
                break;
            default:
                rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
        }
    }

    @Override
    protected void doPost(HttpServletRequest rq, HttpServletResponse rp)
        throws ServletException, IOException {

        String opcao = rq.getParameter("opcao");
        if (opcao == null || opcao.isEmpty()) {
            opcao = "login";
        }

        try {
            switch (opcao) {
                case "login":
                    autenticar(rq, rp);
                    break;
                case "register":
                    cadastrar(rq, rp);
                    break;
                default:
                    rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
            }
        } catch (Exception e) {
            rq.setAttribute("erro", "Erro inesperado: " + e.getMessage());
            rq.getRequestDispatcher("/login.jsp").forward(rq, rp);
        }
    }

    private void autenticar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String email = request.getParameter("email");
        String senha = request.getParameter("senha");

        if (email == null || email.isEmpty() || senha == null || senha.isEmpty()) {
            request.setAttribute("erro", "Preencha e-mail e senha.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        Usuario usuario = usuarioDao.buscarUsuarioPorEmail(email);

        if (usuario == null) {
            request.setAttribute("erro", "E-mail ou senha inválidos.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        if (!Boolean.TRUE.equals(usuario.getAtivo())) {
            request.setAttribute("erro", "Usuário inativo. Procure o administrador.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        if (!BCrypt.checkpw(senha, usuario.getSenha())) {
            request.setAttribute("erro", "E-mail ou senha inválidos.");
            request.getRequestDispatcher("/login.jsp").forward(request, response);
            return;
        }

        // Cria a sessão e armazena o usuário logado
        HttpSession session = request.getSession();
        session.setAttribute("usuarioLogado", usuario);
        session.setAttribute("usuarioPapel", usuario.getPapel());
        session.setMaxInactiveInterval(30 * 60); // 30 minutos

        response.sendRedirect(request.getContextPath() + "/AdminUserSpace.jsp");
    }

    private void cadastrar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        String nome = request.getParameter("nome");
        String email = request.getParameter("email");
        String senha = request.getParameter("senha");
        String confirmarSenha = request.getParameter("confirmarSenha");
        String papel = request.getParameter("papel");

        if (nome == null || nome.isEmpty() || email == null || email.isEmpty()
            || senha == null || senha.isEmpty()) {
            request.setAttribute("erro", "Preencha todos os campos obrigatórios.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        if (!senha.equals(confirmarSenha)) {
            request.setAttribute("erro", "A senha e a confirmação não coincidem.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        if (usuarioDao.emailExiste(email)) {
            request.setAttribute("erro", "Já existe um cadastro com este e-mail.");
            request.getRequestDispatcher("/register.jsp").forward(request, response);
            return;
        }

        if (papel == null || (!"ADMIN".equalsIgnoreCase(papel) && !"CLIENTE".equalsIgnoreCase(papel))) {
            papel = "CLIENTE";
        }

        Usuario usuario = new Usuario();
        usuario.setNome_usuario(nome);
        usuario.setEmail_usuario(email);
        usuario.setSenha(BCrypt.hashpw(senha, BCrypt.gensalt()));
        usuario.setPapel(papel);
        usuario.setAtivo(true);

        usuarioDao.salvarUsuario(usuario);

        request.setAttribute("sucesso", "Cadastro realizado com sucesso! Faça login.");
        request.getRequestDispatcher("/login.jsp").forward(request, response);
    }

    private void logout(HttpServletRequest request, HttpServletResponse response)
        throws IOException {

        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }
}
