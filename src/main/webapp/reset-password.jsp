<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-css/bootstrap.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css" />
        <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />
        <title>Restaurante Delivery - Redefinir Senha</title>
    </head>
    <body class="bg-light">
        <div class="container d-flex align-items-center justify-content-center" style="min-height: 100vh;">
            <div class="card shadow p-4" style="width: 100%; max-width: 420px;">
                <div class="card-body">
                    <h4 class="card-title mb-4 text-center">Redefinir senha</h4>
                    <p class="text-muted small text-center mb-4">
                        Escolha uma nova senha para sua conta.
                    </p>

                    <c:if test="${not empty erro}">
                        <div class="alert alert-danger">${erro}</div>
                    </c:if>
                    <c:if test="${not empty sucesso}">
                        <div class="alert alert-success">${sucesso}</div>
                    </c:if>

                    <c:if test="${empty sucesso}">
                        <form name="redefinicao" method="post"
                              action="${pageContext.request.contextPath}${URL_BASE}/ResetPasswordController">
                            <input type="hidden" name="token" value="${token}" />

                            <div class="mb-3 text-start">
                                <label class="form-label">Nova senha</label>
                                <input type="password" name="senha" class="form-control" required
                                       placeholder="••••••••" />
                            </div>
                            <div class="mb-3 text-start">
                                <label class="form-label">Confirmar nova senha</label>
                                <input type="password" name="confirmarSenha" class="form-control" required
                                       placeholder="••••••••" />
                            </div>
                            <button type="submit" class="btn btn-success w-100">Redefinir senha</button>
                        </form>

                        <div class="mt-3 text-center">
                            <a href="${pageContext.request.contextPath}/login.jsp"
                               class="btn btn-outline-secondary">Voltar ao login</a>
                        </div>
                    </c:if>
                </div>
            </div>
        </div>
        <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js"></script>
    </body>
</html>
