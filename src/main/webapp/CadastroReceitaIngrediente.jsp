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
            Cadastro Item da Receita
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaIngredienteController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_receita_ingrediente" value="${id_receita_ingrediente}" />

                <p>
                    <label>Receita: </label>
                    <select name="id_receita">
                        <option value="0">Selecione uma receita</option>
                        <c:forEach var="receita" items="${listaReceitas}">
                            <c:choose>
                                <c:when test="${receita.id_receita eq id_receita}">
                                    <option selected value="${receita.id_receita}">${receita.id_receita} - ${receita.produto != null ? receita.produto.nome_produto : receita.semiProduto != null ? receita.semiProduto.nome_semi_produto : ''}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${receita.id_receita}">${receita.id_receita} - ${receita.produto != null ? receita.produto.nome_produto : receita.semiProduto != null ? receita.semiProduto.nome_semi_produto : ''}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <p>
                    <label>Ingrediente: </label>
                    <select name="id_ingrediente">
                        <option value="0">Selecione um ingrediente</option>
                        <c:forEach var="ingrediente" items="${listaIngredientes}">
                            <c:choose>
                                <c:when test="${ingrediente.id_ingrediente eq id_ingrediente}">
                                    <option selected value="${ingrediente.id_ingrediente}">${ingrediente.nome_ingrediente}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${ingrediente.id_ingrediente}">${ingrediente.nome_ingrediente}</option>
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
                    <label>Quantidade: </label>
                    <input type="number" step="0.001" name="quantidade" value="${quantidade}" size="40" required />
                </p>

                <p>
                    <label>Unidade de medida: </label>
                    <input type="text" name="unidade_medida" value="${unidade_medida}" size="40" required />
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />

            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaIngredienteController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaReceitaIngredientes}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>RECEITA</th>
                    <th>INGREDIENTE</th>
                    <th>SEMI-PRODUTO</th>
                    <th>QUANTIDADE</th>
                    <th>UNIDADE</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="item" items="${listaReceitaIngredientes}">
                <tr>
                    <td>${item.id_receita_ingrediente}</td>
                    <td>${item.receita != null ? item.receita.id_receita : ''}</td>
                    <td>${item.ingrediente != null ? item.ingrediente.nome_ingrediente : ''}</td>
                    <td>${item.semiProduto != null ? item.semiProduto.nome_semi_produto : ''}</td>
                    <td>${item.quantidade}</td>
                    <td>${item.unidade_medida}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaIngredienteController">

                            <input type="hidden" value="${item.id_receita_ingrediente}" name="id_receita_ingrediente" /> 
                            <input type="hidden" value="${item.id_receita}" name="id_receita" /> 
                            <input type="hidden" value="${item.id_ingrediente}" name="id_ingrediente" />
                            <input type="hidden" value="${item.id_semi_produto}" name="id_semi_produto" />
                            <input type="hidden" value="${item.quantidade}" name="quantidade" />
                            <input type="hidden" value="${item.unidade_medida}" name="unidade_medida" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ReceitaIngredienteController">
                    
                            <input type="hidden" value="${item.id_receita_ingrediente}" name="id_receita_ingrediente" /> 
                            <input type="hidden" value="${item.id_receita}" name="id_receita" /> 
                            <input type="hidden" value="${item.id_ingrediente}" name="id_ingrediente" />
                            <input type="hidden" value="${item.id_semi_produto}" name="id_semi_produto" />
                            <input type="hidden" value="${item.quantidade}" name="quantidade" />
                            <input type="hidden" value="${item.unidade_medida}" name="unidade_medida" />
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
