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
            <div class="top-section">
                <img src="images/tudiminas_logo_alt.svg" alt="The title tudiminas beside a steaming ceramic pot" />
            </div>

            <div class="line"></div>
            
            <div class="middle-section">
                <label for="operacao">Operação</label>
                <nav class="side-menu" id="operacao">
                        <ul class="column-menu">
                            <li class="dropdown">
                                <a class="dropdown-toggle" data-bs-toggle="collapse" data-bs-target="#cadastroMenu" href="#" aria-expanded="false">
                                    Cadastro
                                </a>
                                <ul class="dropdown-menu collapse" id="cadastroMenu">
                                    <li><a href="CadastroFornecedor.jsp" class="dropdown-item">Fornecedores</a></li>
                                    <li><a href="CadastroIngrediente.jsp" class="dropdown-item">Ingredientes</a></li>
                                    <li><a href="CadastroPedido.jsp" class="dropdown-item">Pedidos</a></li>
                                    <li><a href="CadastroProduto.jsp" class="dropdown-item">Produtos</a></li>
                                    <li><a href="CadastroSemiProduto.jsp" class="dropdown-item">Semi-Produtos</a></li>
                                </ul>
                            </li>
                            <li><a href="">Resumo do dia</a></li>
                            <li><a href="">Pedidos</a></li>
                            <li><a href="">Abertura/Fechamento</a></li>
                        </ul>
                </nav>

                <label for="gestao">Gestão</label>
                <nav class="side-menu" id="gestao">
                    <ul class="column-menu">
                        <li><a href="#">Estoque</a></li>
                        <li><a href="#">Relatórios</a></li>
                        <li><a href="#">Funcionários</a></li>
                    </ul>
                </nav>

                <label for="administracao">Administração</label>
                <nav class="side-menu" id="administracao">
                    <ul class="column-menu">
                        <li><a href="#">Financeiro</a></li>
                        <li><a href="#">Configurações</a></li>
                        <li><a href="#">Usuários e acessos</a></li>
                        <li><a href="#">Logs do sistema</a></li>
                    </ul>
                </nav>
            </div>
            
            <div class="line"></div>
            
            <div class="bottom-section">
            </div>
        </div>

    </body>
    <footer>
    </footer>
</html>