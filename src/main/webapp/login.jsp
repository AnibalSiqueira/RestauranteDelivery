<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-css/bootstrap.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css" />
        <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />
        <title>Restaurante Delivery - Login</title>
    </head>
    <body class="bg-light">
        <div class="container d-flex align-items-center justify-content-center" style="min-height: 100vh;">
            <div class="card shadow p-4" style="width: 100%; max-width: 420px;">
                <div class="card-body text-center">
                    <h4 class="card-title mb-4">Bem-vindo ao Restaurante Delivery</h4>

                    <c:if test="${not empty erro}">
                        <div class="alert alert-danger">${erro}</div>
                    </c:if>
                    <c:if test="${not empty sucesso}">
                        <div class="alert alert-success">${sucesso}</div>
                    </c:if>

                    <form name="login" method="post" action="${pageContext.request.contextPath}${URL_BASE}/AuthController">
                        <input type="hidden" name="opcao" value="login" />

                        <div class="mb-3 text-start">
                            <label class="form-label">E-mail</label>
                            <input type="email" name="email" class="form-control" required
                                   placeholder="seu@email.com" />
                        </div>
                        <div class="mb-3 text-start">
                            <label class="form-label">Senha</label>
                            <input type="password" name="senha" class="form-control" required
                                   placeholder="••••••••" />
                        </div>
                        <button type="submit" class="btn btn-primary w-100">Entrar</button>
                    </form>

                    <div class="mt-4 text-center">
                        <p class="mb-1">Não tem uma conta?</p>
                        <a href="${pageContext.request.contextPath}${URL_BASE}/AuthController?opcao=register"
                           class="btn btn-outline-secondary">Cadastrar-se</a>
                    </div>
                    <div class="mt-2 text-center">
                        <a href="${pageContext.request.contextPath}${URL_BASE}/ForgotPasswordController"
                           class="btn btn-link text-decoration-none small">Esqueci minha senha</a>
                    </div>
                </div>
            </div>
        </div>
        <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js"></script>
    </body>
</html>
