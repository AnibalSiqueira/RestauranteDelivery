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
            Cadastro Receita
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_receita" value="${id_receita}" />

                <p>
                    <label>Produto: </label>
                    <select name="id_produto">
                        <option value="0">Selecione um produto</option>
                        <c:forEach var="produto" items="${listaProdutos}">
                            <c:choose>
                                <c:when test="${produto.id_produto eq id_produto}">
                                    <option selected value="${produto.id_produto}">${produto.nome_produto}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${produto.id_produto}">${produto.nome_produto}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <p>
                    <label>Semi-Produto: </label>
                    <select name="id_semi_produto">
                        <option value="0">Selecione um semi-produto</option>
                        <c:forEach var="semiProduto" items="${listaSemiProdutos}">
                            <c:choose>
                                <c:when test="${semiProduto.id_semi_produto eq id_semi_produto}">
                                    <option selected value="${semiProduto.id_semi_produto}">${semiProduto.nome_semi_produto}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${semiProduto.id_semi_produto}">${semiProduto.nome_semi_produto}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <p>
                    <label>Descrição da receita: </label>
                    <textarea rows="5" name="descricao_receita" size="60">${descricao_receita}</textarea>
                </p>

                <p>
                    <label>Porções: </label>
                    <input type="number" name="porcoes" value="${porcoes}" min="1" required />
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />

            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaReceitas}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>PRODUTO</th>
                    <th>SEMI-PRODUTO</th>
                    <th>DESCRIÇÃO</th>
                    <th>PORÇÕES</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="receita" items="${listaReceitas}">
                <tr>
                    <td>${receita.id_receita}</td>
                    <td>${receita.produto != null ? receita.produto.nome_produto : ''}</td>
                    <td>${receita.semiProduto != null ? receita.semiProduto.nome_semi_produto : ''}</td>
                    <td>${receita.descricao_receita}</td>
                    <td>${receita.porcoes}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaController">

                            <input type="hidden" value="${receita.id_receita}" name="id_receita" /> 
                            <input type="hidden" value="${receita.id_produto}" name="id_produto" /> 
                            <input type="hidden" value="${receita.id_semi_produto}" name="id_semi_produto" />
                            <input type="hidden" value="${receita.descricao_receita}" name="descricao_receita" />
                            <input type="hidden" value="${receita.porcoes}" name="porcoes" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaController">
                    
                            <input type="hidden" value="${receita.id_receita}" name="id_receita" /> 
                            <input type="hidden" value="${receita.id_produto}" name="id_produto" /> 
                            <input type="hidden" value="${receita.id_semi_produto}" name="id_semi_produto" />
                            <input type="hidden" value="${receita.descricao_receita}" name="descricao_receita" />
                            <input type="hidden" value="${receita.porcoes}" name="porcoes" />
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