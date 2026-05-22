<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />

    <!-- CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-css/bootstrap.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/menu.css" />
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/cadastro.css" />

    <title>Restaurante Delivery</title>

    <!-- Favicon -->
    <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />

</head>

<body>
    <%@ include file="menu.jsp" %>

    <div class="right-panel">
        <h1>
            Cadastro Produto
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/SemiProdutoController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_semi_produto" value="${id_semi_produto}" />

                <p>
                    <label>Nome do semi semiProduto: </label>
                    <input type="text" name="nome_semi_produto" value="${nome_semi_produto}" size="40" required />
                </p>

                <p>
                    <label>Descrição: </label>
                    <input type="text" name="descricao_semi_produto" value="${descricao_semi_produto}" size="40" />
                </p>

                <p>
                    <label>Unidade de medida: </label>
                    <input type="text" name="unidade_medida" value="${unidade_medida}" size="60" required />
                </p>

                <p>
                    <label>Estoque atual: </label>
                    <input type="text" name="estoque_atual" value="${estoque_atual}" size="30" required />
                </p>

                <p>
                    <label>Custo de produção: </label>
                    <input type="text" name="custo_producao" value="${custo_producao}" size="30" required />
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />
            
            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/SemiProdutoController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaSemiProduto}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME</th>
                    <th>DESCRIÇÃO</th>
                    <th>UNIDADE</th>
                    <th>CUSTO PRODUÇÃO</th>
                    <th>CUSTO UNITARIO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="semiProduto" items="${listaSemiProduto}">
                <tr>
                    <td>${semiProduto.id_semi_produto}</td>
                    <td>${semiProduto.nome_semi_produto}</td>
                    <td>${semiProduto.descricao_semi_produto}</td>
                    <td>${semiProduto.unidade_medida}</td>
                    <td>${semiProduto.estoque_atual}</td>
                    <td>${semiProduto.custo_producao}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/SemiProdutoController">
                    
                            <input type="hidden" name="id_semi_produto" value="${semiProduto.id_semi_produto}" />
                            <input type="hidden" name="nome_semi_produto" value="${semiProduto.nome_semi_produto}" />
                            <input type="hidden" name="descricao_semi_produto" value="${semiProduto.descricao_semi_produto}" />
                            <input type="hidden" name="unidade_medida" value="${semiProduto.unidade_medida}" />
                            <input type="hidden" name="estoque_atual" value="${semiProduto.estoque_atual}" />
                            <input type="hidden" name="custo_producao" value="${semiProduto.custo_producao}" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/SemiProdutoController">
                    
                            <input type="hidden" name="id_semi_produto" value="${semiProduto.id_semi_produto}" />
                            <input type="hidden" name="nome_semi_produto" value="${semiProduto.nome_semi_produto}" />
                            <input type="hidden" name="descricao_semi_produto" value="${semiProduto.descricao_semi_produto}" />
                            <input type="hidden" name="unidade_medida" value="${semiProduto.unidade_medida}" />
                            <input type="hidden" name="estoque_atual" value="${semiProduto.estoque_atual}" />
                            <input type="hidden" name="custo_producao" value="${semiProduto.custo_producao}" />
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                    
                            <button type="submit">Excluir</button>
                    
                        </form>
                    
                    </td>
                
                </tr>
            </c:forEach>
        </table>
    </div>

    <!-- JS -->
    <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js" ></script>

</body>
</html>