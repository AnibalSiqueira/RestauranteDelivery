<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-css/bootstrap.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css" />
        <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />
        <title>Restaurante Delivery - Cadastro</title>
    </head>
    <body class="bg-light">
        <div class="container d-flex align-items-center justify-content-center" style="min-height: 100vh;">
            <div class="card shadow p-4" style="width: 100%; max-width: 460px;">
                <div class="card-body">
                    <h4 class="card-title mb-4 text-center">Criar nova conta</h4>

                    <c:if test="${not empty erro}">
                        <div class="alert alert-danger">${erro}</div>
                    </c:if>

                    <form name="cadastro" method="post" action="${pageContext.request.contextPath}${URL_BASE}/AuthController">
                        <input type="hidden" name="opcao" value="register" />

                        <div class="mb-3 text-start">
                            <label class="form-label">Nome completo</label>
                            <input type="text" name="nome" class="form-control" required
                                   placeholder="Nome completo" />
                        </div>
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
                        <div class="mb-3 text-start">
                            <label class="form-label">Confirmar senha</label>
                            <input type="password" name="confirmarSenha" class="form-control" required
                                   placeholder="••••••••" />
                        </div>
                        <div class="mb-3 text-start">
                            <label class="form-label">Tipo de acesso</label>
                            <select name="papel" class="form-select">
                                <option value="CLIENTE">Cliente</option>
                                <option value="ADMIN">Administrador</option>
                            </select>
                        </div>
                        <button type="submit" class="btn btn-success w-100">Cadastrar</button>
                    </form>

                    <div class="mt-4 text-center">
                        <p class="mb-1">Já tem uma conta?</p>
                        <a href="${pageContext.request.contextPath}/login.jsp" class="btn btn-outline-primary">Entrar</a>
                    </div>
                </div>
            </div>
        </div>
        <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js"></script>
    </body>
</html>
