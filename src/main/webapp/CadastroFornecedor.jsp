<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />

    <!-- CSS -->
    <link rel="stylesheet" href="css/bootstrap-css/bootstrap.css" />
    <link rel="stylesheet" href="css/styles.css" />
    <link rel="stylesheet" href="css/menu.css" />
    <link rel="stylesheet" href="css/cadastroFornecedor.css" />

    <!-- JS -->
    <script src="js/bootstrap-js/bootstrap.bundle.js"></script>

    <title>Restaurante Delivery</title>

    <!-- Favicon -->
    <link rel="icon" type="image/svg+xml" href="images/tudiminas_icon.svg" />

</head>

<header>

<body>
    <%@ include file="menu.jsp" %>

    <div class="right-panel">
        <h1>
            Cadastro Fornecedor
        </h1>

        <div class="main-form">
            <form name="cadastro" method="post" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_fornecedor" value="${id_fornecedor}" />

                <p>
                    <label>CNPJ: </label>
                    <input type="text" name="cnpj_fornecedor" value="${cnpj_fornecedor}" size="40" placeholder="00.000.000/0000-00" />
                </p>

                <p>
                    <label>Razão social: </label>
                    <input type="text" name="razao_social_fornecedor" value="${razao_social_fornecedor}" size="40" />
                </p>

                <p>
                    <label>Nome fantasia: </label>
                    <input type="text" nome="nome_fantasia_fornecedor" value="${nome_fantasia_fornecedor}" size="40" />
                </p>

                <p>
                    <label>Endereço: </label>
                    <input type="text" nome="endereco_fornecedor" value="${endereco_fornecedor}" size="60" placeholder="Av. Holanda, 173 - Residencial oliveira" />
                </p>

                <p>
                    <label>Telefone: </label>
                    <input type="text" nome="telefone_fornecedor" value="${telefone_fornecedor}" size="30" placeholder="(35) 12345-6789" />
                </p>

                <p>
                    <label>Email: </label>
                    <input type="text" nome="email_fornecedor" value="${email_fornecedor}" size="30" placeholder="seuemail@dominio.com" />
                </p>

                <p>
                    <label>Ativo: </label>
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />
            
            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CidadeControlador">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaFornecedor}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>CNPJ</th>
                    <th>RAZAO SOCIAL</th>
                    <th>NOME FANTASIA</th>
                    <th>ENDEREÇO</th>
                    <th>TELEFONE</th>
                    <th>EMAIL</th>
                    <th>ATIVO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="fornecedor" items="${listaFornecedor}">
                <tr>
                    <td>${fornecedor.id_fornecedor}</td>
                    <td>${fornecedor.cnpj_fornecedor}</td>
                    <td>${fornecedor.razao_social_fornecedor}</td>
                    <td>${fornecedor.nome_fantasia_fornecedor}</td>
                    <td>${fornecedor.endereco_fornecedor}</td>
                    <td>${fornecedor.telefone_fornecedor}</td>
                    <td>${fornecedor.email_fornecedor}</td>
                    <td>${fornecedor.ativo}</td>
                    <td>
                        <form name="cadastro" method="post" action="${pageContext.request.contextPath}${URL_BASE}/FornecedorController">
                    
                            <input type="hidden" name="id_fornecedor" value="${id_fornecedor}" />
                            <input type="hidden" name="" value="${}" />
                            <input type="hidden" name="" value="${}" />
                            <input type="hidden" name="" value="${}" />
                            <input type="hidden" name="" value="${}" />
                            <input type="hidden" name="" value="${}" />
                            <input type="hidden" name="" value="${}" />
                            <input type="hidden" name="" value="${}" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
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
    </div>
</body>
</html>
