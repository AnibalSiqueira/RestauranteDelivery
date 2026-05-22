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
            Cadastro Ingrediente
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngredienteController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_ingrediente"value="${id_ingrediente}" />

                <p>
                    <label>Nome: </label>
                    <input type="text" id="nome_ingrediente" name="nome_ingrediente" value="${nome_ingrediente}" size="40" required />
                </p>

                <p>
                    <label>Unidade de medida: </label>
                    <input type="text" name="unidade_medida" value="${unidade_medida}" placeholder="ml" size="40" required />
                </p>

                <p>
                    <label>Estoque atual: </label>
                    <input type="text" name="estoque_atual" value="${estoque_atual}" size="40" required />
                </p>

                <p>
                    <label>Estoque minimo: </label>
                    <input type="text" name="estoque_minimo" value="${estoque_minimo}" size="60" required />
                </p>

                <p>
                    <label>Custo unitario: </label>
                    <input type="text" id="custo_unitario" name="custo_unitario" value="${custo_unitario}" size="30" placeholder="17.90" required />
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />
            
            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngredienteController">

                <input type="submit" value="Cancelar" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaIngrediente}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME</th>
                    <th>UNIDADE</th>
                    <th>ESTOQUE ATUAL</th>
                    <th>ESTOQUE MINIMO</th>
                    <th>CUSTO UNITARIO</th>
                    <th>EDITAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="ingrediente" items="${listaIngrediente}">
                <tr>
                    <td>${ingrediente.id_ingrediente}</td>
                    <td>${ingrediente.nome_ingrediente}</td>
                    <td>${ingrediente.unidade_medida}</td>
                    <td>${ingrediente.estoque_atual}</td>
                    <td>${ingrediente.estoque_minimo}</td>
                    <td>${ingrediente.custo_unitario}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngredienteController">
                    
                            <input value="${ingrediente.id_ingrediente}" type="hidden" name="id_ingrediente" />
                            <input value="${ingrediente.nome_ingrediente}" type="hidden" name="nome_ingrediente" />
                            <input value="${ingrediente.unidade_medida}" type="hidden" name="unidade_medida" />
                            <input value="${ingrediente.estoque_atual}" type="hidden" name="estoque_atual" />
                            <input value="${ingrediente.estoque_minimo}" type="hidden" name="estoque_minimo" />
                            <input value="${ingrediente.custo_unitario}" type="hidden" name="custo_unitario" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/IngredienteController">
                    
                            <input value="${ingrediente.id_ingrediente}" type="hidden" name="id_ingrediente" />
                            <input value="${ingrediente.nome_ingrediente}" type="hidden" name="nome_ingrediente" />
                            <input value="${ingrediente.unidade_medida}" type="hidden" name="unidade_medida" />
                            <input value="${ingrediente.estoque_atual}" type="hidden" name="estoque_atual" />
                            <input value="${ingrediente.estoque_minimo}" type="hidden" name="estoque_minimo" />
                            <input value="${ingrediente.custo_unitario}" type="hidden" name="custo_unitario" />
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
    <%-- <script src="${pageContext.request.contextPath}/js/ingrediente.js" ></script> 
        Useless for now--%>

</body>
</html>
