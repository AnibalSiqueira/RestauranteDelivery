<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-br">
    <head>

        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />

        <!-- CSS -->
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-css/bootstrap.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css" />
        <link rel="stylesheet" href="${pageContext.request.contextPath}/css/indexPage.css" />

        <!-- JS -->
        <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js"></script>

        <title>Restaurante Delivery</title>

        <!-- Favicon -->
        <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />

    </head>

    <body class="index-body">

        <div class="login-window">
            <div class="left-panel">
                <div class="left-content">
                    <img
                    src="images/tudiminas_icon.svg"
                    alt="A ceramic pot with a open lid"
                    />

                    <h1>TUDIMINAS</h1>
                    <h3>Cozinha Mineira</h3>

                    <div class="line"></div>

                    <h2>O sabor de Minas Gerais,</h2>
                    <h2>direto na sua mesa.</h2>

                </div>
            </div>
            <div class="right-panel">
                <div class="right-content">
                    <h1>Bem-vindo de volta</h1>
                    <h3>Entre na sua conta para continuar</h3>
                    <form class="auth-form" name="login" method="post">
                        <div class="input-text">
                            <label for="username" class="form-label">Usuário</label>
                            <input
                            type="text"
                            class="form-control"
                            name="username"
                            id="username"
                            placeholder="Rogerio"
                            />
                        </div>
                        <div class="right-line"></div>
                        <div class="input-text">
                            <label for="passwd" class="form-label">Senha</label>
                            <input
                            type="password"
                            class="form-control"
                            name="passwd"
                            id="passwd"
                            placeholder="123456"
                            />
                        </div>
                        <div class="right-line"></div>
                        <div class="buttons">
                            <input
                            class="btn btn-outline-dark text-light button"
                            type="submit"
                            value="enviar"
                            name="Entrar"
                            />
                            <input
                            class="btn btn-outline-dark text-light button"
                            type="reset"
                            value="cancelar"
                            name="cancelar"
                            />
                        </div>
                    </form>
                </div>
            </div>
        </div>

    </body>
</html>
