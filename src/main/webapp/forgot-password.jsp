<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-css/bootstrap.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css" />
        <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />
        <title>Restaurante Delivery - Recuperar Senha</title>
    </head>
    <body class="bg-light">
        <div class="container d-flex align-items-center justify-content-center" style="min-height: 100vh;">
            <div class="card shadow p-4" style="width: 100%; max-width: 420px;">
                <div class="card-body">
                    <h4 class="card-title mb-4 text-center">Recuperação de senha</h4>
                    <p class="text-muted small text-center mb-4">
                        Informe seu e-mail para receber o link de redefinição de senha.
                    </p>

                    <c:if test="${not empty mensagem}">
                        <div class="alert alert-info">${mensagem}</div>
                    </c:if>

                    <form name="recuperacao" method="post"
                          action="${pageContext.request.contextPath}${URL_BASE}/ForgotPasswordController">
                        <input type="hidden" name="opcao" value="recuperar" />

                        <div class="mb-3 text-start">
                            <label class="form-label">E-mail</label>
                            <input type="email" name="email" class="form-control" required
                                   placeholder="seu@email.com" />
                        </div>
                        <button type="submit" class="btn btn-primary w-100">Enviar link</button>
                    </form>

                    <div class="mt-4 text-center">
                        <a href="${pageContext.request.contextPath}/login.jsp"
                           class="btn btn-outline-secondary">Voltar ao login</a>
                    </div>
                </div>
            </div>
        </div>
        <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js"></script>
    </body>
</html>
