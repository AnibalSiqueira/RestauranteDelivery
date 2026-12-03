package com.tudiminas.filter;

import com.tudiminas.model.entity.Usuario;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;

/**
 * Filtro de autenticação e autorização.
 *
 * - Páginas públicas (login, cadastro, recuperação de senha, recursos estáticos)
 *   são acessíveis sem sessão.
 * - Qualquer outra página exige um usuário logado na sessão.
 * - Páginas de administração (Cadastro*.jsp e AdminUserSpace.jsp) exigem papel ADMIN.
 */
@WebFilter(urlPatterns = "/*")
public class AuthFilter implements Filter {

    private static final String[] PUBLIC_PATHS = {
        "/index.jsp",
        "/login.jsp",
        "/register.jsp",
        "/forgot-password.jsp",
        "/reset-password.jsp",
        "/com/tudiminas/controller/AuthController",
        "/com/tudiminas/controller/ForgotPasswordController",
        "/com/tudiminas/controller/ResetPasswordController"
    };

    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // nada a inicializar
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
        throws IOException, ServletException {

        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String contextPath = httpRequest.getContextPath();
        String uri = httpRequest.getRequestURI();
        String path = uri.substring(contextPath.length());

        // Recursos estáticos sempre liberados
        if (path.startsWith("/css/") || path.startsWith("/js/")
            || path.startsWith("/images/") || path.startsWith("/WEB-INF/")) {
            chain.doFilter(request, response);
            return;
        }

        // Páginas públicas liberadas
        if (isPublic(path)) {
            chain.doFilter(request, response);
            return;
        }

        // Exige autenticação
        HttpSession session = httpRequest.getSession(false);
        Usuario usuario = (session != null) ? (Usuario) session.getAttribute("usuarioLogado") : null;

        if (usuario == null) {
            httpResponse.sendRedirect(contextPath + "/login.jsp");
            return;
        }

        // Páginas administrativas exigem papel ADMIN
        if (isAdminPage(path) && !usuario.isAdmin()) {
            httpResponse.sendRedirect(contextPath + "/menu.jsp?erro=acesso_negado");
            return;
        }

        chain.doFilter(request, response);
    }

    @Override
    public void destroy() {
        // nada a destruir
    }

    private boolean isPublic(String path) {
        for (String p : PUBLIC_PATHS) {
            if (path.equals(p)) {
                return true;
            }
        }
        return false;
    }

    private boolean isAdminPage(String path) {
        return path.contains("/Cadastro") || path.equals("/AdminUserSpace.jsp");
    }
}
