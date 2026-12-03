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
            Cadastro Cliente
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_cliente" value="${id_cliente}" />

                <div class="row mb-3">
                    <div class="col-md-6">
                        <label>Nome:</label>
                        <input type="text" name="nome_cliente" class="form-control" value="${nome_cliente}" size="40" required />
                    </div>
                    <div class="col-md-6">
                        <label>Telefone:</label>
                        <input type="text" id="telefone_cliente" name="telefone_cliente" class="form-control" value="${telefone_cliente}" size="30" placeholder="(35) 12345-6789" />
                    </div>
                </div>

                <div class="row mb-3">
                    <div class="col-md-6">
                        <label>Email:</label>
                        <input type="email" name="email_cliente" class="form-control" value="${email_cliente}" size="30" placeholder="seuemail@dominio.com" />
                    </div>
                    <div class="col-md-6">
                        <label>Ativo:</label>
                        <select name="ativo" class="form-select">
                            <option value="true" ${ativo == 'true' ? 'selected' : ''}>Sim</option>
                            <option value="false" ${ativo == 'false' ? 'selected' : ''}>Não</option>
                        </select>
                    </div>
                </div>

                <div class="row mb-3">
                    <div class="col-12">
                        <label>Endereço:</label>
                        <input type="text" name="endereco_cliente" class="form-control" value="${endereco_cliente}" size="60" placeholder="Av. Holanda, 173 - Residencial oliveira" />
                    </div>
                </div>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />
            
            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaClientes}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>NOME</th>
                    <th>TELEFONE</th>
                    <th>EMAIL</th>
                    <th>ENDEREÇO</th>
                    <th>ATIVO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="cliente" items="${listaClientes}">
                <tr>
                    <td>${cliente.id_cliente}</td>
                    <td>${cliente.nome_cliente}</td>
                    <td>${cliente.telefone_cliente}</td>
                    <td>${cliente.email_cliente}</td>
                    <td>${cliente.endereco_cliente}</td>
                    <td>${cliente.ativo}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteController">
                    
                            <input type="hidden" name="id_cliente" value="${cliente.id_cliente}" />
                            <input type="hidden" name="nome_cliente" value="${cliente.nome_cliente}" />
                            <input type="hidden" name="telefone_cliente" value="${cliente.telefone_cliente}" />
                            <input type="hidden" name="email_cliente" value="${cliente.email_cliente}" />
                            <input type="hidden" name="endereco_cliente" value="${cliente.endereco_cliente}" />
                            <input type="hidden" name="ativo" value="${cliente.ativo}" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit" class="btn btn-sm btn-warning">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/ClienteController">
                    
                            <input type="hidden" name="id_cliente" value="${cliente.id_cliente}" />
                            <input type="hidden" name="nome_cliente" value="${cliente.nome_cliente}" />
                            <input type="hidden" name="telefone_cliente" value="${cliente.telefone_cliente}" />
                            <input type="hidden" name="email_cliente" value="${cliente.email_cliente}" />
                            <input type="hidden" name="endereco_cliente" value="${cliente.endereco_cliente}" />
                            <input type="hidden" name="ativo" value="${cliente.ativo}" />
                            <input type="hidden" name="opcao" value="confirmarExcluir"/>
                    
                            <button type="submit" class="btn btn-sm btn-danger">Excluir</button>
                    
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