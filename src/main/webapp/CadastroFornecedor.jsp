<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
    <head>

        <meta charset="UTF-8" />
        <meta name="viewport" content="width=device-width, initial-scale=1.0" />

        <!-- CSS -->
        <link rel="stylesheet" href="css/bootstrap-css/bootstrap.css" />
        <link rel="stylesheet" href="css/styles.css" />
        <link rel="stylesheet" href="css/cadastro.css" />

        <!-- JS -->
        <script src="js/bootstrap-js/bootstrap.bundle.js"></script>

        <title>Restaurante Delivery</title>

        <!-- Favicon -->
        <link rel="icon" type="image/svg+xml" href="images/tudiminas_icon.svg" />

    </head>

    <header>

        <%@include file="menu.jsp" %>

    </header>

    <body>

        <h1>
            Cadastro Cidade
        </h1>

        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">

            <input type="hidden" name="opcao" value="${opcao}" />
            <input type="hidden" name="codigoCidade" value="${codigoCidade}" />

            <p>
                <label>Cidade: </label>
                <input type="text" name="nomeCidade" value="${nomeCidade}" size="40">
            </p>

            <p>
                <label>Uf: </label>
                <input type="text" name="ufCidade" value="${ufCidade}" size="5">
            </p>

            <input type="submit" value="Salvar" name="Salvar" style="float:left; margin-right: 3px">

        </form>

        <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">

            <input type="submit" value="Cancelar" name="btnCancelar">
            <input type="hidden" name="opcao" value="cancelar">

        </form>

        <h2>
            ${mensagem}
        </h2>

        <table border="1">

            <c:if test="${not empty listaCidade}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME</th>
                    <th>UF</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>

            <c:forEach var="cidade" items="${listaCidade}">
            <tr>
                <td>${cidade.codigoCidade}</td>
                <td>${cidade.nomeCidade}</td>
                <td>${cidade.ufCidade}</td>
                <td>
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">

                        <input type="hidden" name="codigoCidade" value="${cidade.codigoCidade}"/>
                        <input type="hidden" name="nomeCidade" value="${cidade.nomeCidade}"/>
                        <input type="hidden" name="ufCidade" value="${cidade.ufCidade}"/>
                        <input type="hidden" name="opcao" value="confirmarAlterar"/>

                        <button type="submit">Alterar</button>

                    </form>

                </td>
                <td>
                    <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">

                        <input type="hidden" name="codigoCidade" value="${cidade.codigoCidade}"/>
                        <input type="hidden" name="nomeCidade" value="${cidade.nomeCidade}"/>
                        <input type="hidden" name="ufCidade" value="${cidade.ufCidade}"/>
                        <input type="hidden" name="opcao" value="confirmarExcluir"/>

                        <button type="submit">Excluir</button>

                    </form>

                </td>

            </tr>
            </c:forEach>
        </table>
    </body>
</html>
