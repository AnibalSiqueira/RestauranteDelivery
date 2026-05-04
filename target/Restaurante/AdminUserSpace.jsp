<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="pt-br">
    <head>

        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />

        <!-- CSS -->
        <link rel="stylesheet" href="css/bootstrap-css/bootstrap.css" />
        <link rel="stylesheet" href="css/styles.css" />
        <link rel="stylesheet" href="css/admuserspace.css" />

        <!-- JS -->
        <script src="js/bootstrap-js/bootstrap.bundle.js"></script>

        <title>Restaurante Delivery</title>

        <!-- Favicon -->
        <link rel="icon" type="image/svg+xml" href="images/tudiminas_icon.svg" />

    </head>

    <header>

        <%-- 
            The file bellow was a generic menu,
            but due to design changes it's deprecated 
        --%>
        <%-- <%@ include file="menu.jsp" %> --%>

    </header>
    <body>

        <div class="left-panel">
            <div class="container-div container-fluid">
                    <div class="collapse navbar-collapse" id="menubar">

            <div class="navbar-brand">

                <a href="userspace.jsp">
                    <img class="icon" src="images/tudiminas_icon.svg" alt="Logotipo da empresa" />
                </a>

                <button data-bs-target="#menubar" data-bs-toggle="collapse" class="navbar-toggler">

                    <span class="fa-solid fa-bars"></span>

                </button>

            </div>

            <div class="collapse navbar-collapse" id="menubar">

                <ul class="navbar-nav">

                    <li class="nav-item"><a class="nav-link" href="#">Home</a></li>
                    <li class="nav-item dropdown">
                        <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown" href="#">
                            Gerenciamento
                        </a>
                        <ul class="dropdown-menu">
                            <li><a href="CadastroFornecedor.jsp" class="dropdown-item">Fornecedores</a></li>
                            <li><a href="CadastroIngrediente.jsp" class="dropdown-item">Ingredientes</a></li>
                            <li><a href="CadastroPedido.jsp" class="dropdown-item">Pedidos</a></li>
                            <li><a href="CadastroProduto.jsp" class="dropdown-item">Produtos</a></li>
                            <li><a href="CadastroSemiProduto.jsp" class="dropdown-item">Semi-Produtos</a></li>
                        </ul>

                    </li>

                    <li class="nav-item dropdown">

                        <a class="nav-link dropdown-toggle" data-bs-toggle="dropdown" href="#">Minha conta</a>
                        <ul class="dropdown-menu">
                            <li><a href="login.html" class="dropdown-item">Sair</a></li>
                            <li><a href="cadastro.html" class="dropdown-item">Cadastro</a></li>
                        </ul>

                    </li>
                    <li class="nav-item"><a class="nav-link" href="#">Contato</a></li>

                </ul>

            </div>
            </div>
        </div>

    </body>
    <footer>
    </footer>
</html>