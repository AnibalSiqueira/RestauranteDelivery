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
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_produto" value="${id_produto}" />

                <p>
                    <label>Nome do produto: </label>
                    <input type="text" name="nome_produto" value="${nome_produto}" size="40" required />
                </p>

                <p>
                    <label>Descrição: </label>
                    <input type="text" name="descricao_produto" value="${descricao_produto}" size="40" />
                </p>

                <p>
                    <label>Categoria do produto: </label>
                    <input type="text" id="categoria_produto" name="categoria_produto" value="${categoria_produto}" size="40" />
                </p>

                <p>
                    <label>Preço de venda: </label>
                    <input type="text" name="preco_venda" value="${preco_venda}" size="60" required />
                </p>

                <p>
                    <label>Custo de produção: </label>
                    <input type="text" name="custo_produto" value="${custo_produto}" size="30" required />
                </p>

                <p>
                    <label>Disponível: </label>
                    <select name="disponivel">
                        <option value="true">Sim</option>
                        <option value="false">Não</option>
                    </select>
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />
            
            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaProdutos}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME PRODUTO</th>
                    <th>DESCRICAO</th>
                    <th>CATEGORIA</th>
                    <th>PREÇO VENDA</th>
                    <th>CUSTO PRODUÇÃO</th>
                    <th>DISPONÍVEL</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="produto" items="${listaProdutos}">
                <tr>
                    <td>${produto.id_produto}</td>
                    <td>${produto.nome_produto}</td>
                    <td>${produto.descricao_produto}</td>
                    <td>${produto.categoria_produto}</td>
                    <td>${produto.preco_venda}</td>
                    <td>${produto.custo_produto}</td>
                    <td>${produto.disponivel}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoController">
                    
                            <input type="hidden" name="id_produto" value="${produto.id_produto}" />
                            <input type="hidden" name="nome_produto" value="${produto.nome_produto}" />
                            <input type="hidden" name="descricao_produto" value="${produto.descricao_produto}" />
                            <input type="hidden" name="categoria_produto" value="${produto.categoria_produto}" />
                            <input type="hidden" name="preco_venda" value="${produto.preco_venda}" />
                            <input type="hidden" name="custo_produto" value="${produto.custo_produto}" />
                            <input type="hidden" name="disponivel" value="${produto.disponivel}" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ProdutoController">
                    
                            <input type="hidden" name="id_produto" value="${produto.id_produto}" />
                            <input type="hidden" name="nome_produto" value="${produto.nome_produto}" />
                            <input type="hidden" name="descricao_produto" value="${produto.descricao_produto}" />
                            <input type="hidden" name="categoria_produto" value="${produto.categoria_produto}" />
                            <input type="hidden" name="preco_venda" value="${produto.preco_venda}" />
                            <input type="hidden" name="custo_produto" value="${produto.custo_produto}" />
                            <input type="hidden" name="disponivel" value="${produto.disponivel}" />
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