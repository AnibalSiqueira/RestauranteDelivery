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
            Cadastro Pedidos
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PedidoController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_pedido" value="${id_pedido}" />

                <p>
                    <label>Data e hora do pedido: </label>
                    <input type="text" id="data_hora_pedido" name="data_hora_pedido" value="${data_hora_pedido}" size="40" readonly />
                </p>

                <p>
                    <label>Nome do cliente: </label>
                    <input type="text" name="nome_cliente" value="${nome_cliente}" size="40" required />
                </p>

                <p>
                    <label>Número do cliente: </label>
                    <input type="text" id="telefone_cliente" name="telefone_cliente" value="${telefone_cliente}" size="40" />
                </p>

                <p>
                    <label>Endereço da entrega: </label>
                    <input type="text" name="endereco_entrega" value="${endereco_entrega}" size="60" required />
                </p>

                <p>
                    <label>Status do pedido: </label>
                    <input type="text" name="status_pedido" value="${status_pedido}" size="30" required />
                </p>

                <p>
                    <label>Valor total: </label>
                    <input type="text" name="valor_total" value="${valor_total}" size="30" required />
                </p>

                <p>
                    <label>Forma de pagamento: </label>
                    <select name="forma_pagamento">
                        <option value="cartao-debito">Cartão - débito</option>
                        <option value="carto-credito">Cartão - crédito</option>
                        <option value="dinheiro">Dinheiro</option>
                        <option value="pix">Pix</option>
                    </select>
                </p>

                <p>
                    <label>Observações</label>
                    <textarea rows="8" name="observacao" value="${observacao}"></textarea>
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />
            
            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PedidoController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaPedidos}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>DATA:HORA</th>
                    <th>NOME CLIENTE</th>
                    <th>TELEFONE CLIENTE</th>
                    <th>ENDEREÇO ENTREGA</th>
                    <th>STATUS PEDIDO</th>
                    <th>VALOR TOTAL</th>
                    <th>FORMA DE PAGAMENTO</th>
                    <th>OBSERVACAO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="pedido" items="${listaPedidos}">
                <tr>
                    <td>${pedido.id_pedido}</td>
                    <td>${pedido.data_hora_pedido}</td>
                    <td>${pedido.nome_cliente}</td>
                    <td>${pedido.telefone_cliente}</td>
                    <td>${pedido.endereco_entrega}</td>
                    <td>${pedido.status_pedido}</td>
                    <td>${pedido.valor_total}</td>
                    <td>${pedido.forma_pagamento}</td>
                    <td>${pedido.observacao}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PedidoController">
                    
                            <input type="hidden" name="id_pedido" value="${pedido.id_pedido}" />
                            <input type="hidden" name="data_hora_pedido" value="${pedido.data_hora_pedido}" />
                            <input type="hidden" name="nome_cliente" value="${pedido.nome_cliente}" />
                            <input type="hidden" name="telefone_cliente" value="${pedido.telefone_cliente}" />
                            <input type="hidden" name="endereco_entrega" value="${pedido.endereco_entrega}" />
                            <input type="hidden" name="status_pedido" value="${pedido.status_pedido}" />
                            <input type="hidden" name="valor_total" value="${pedido.valor_total}" />
                            <input type="hidden" name="forma_pagamento" value="${pedido.forma_pagamento}" />
                            <input type="hidden" name="observacao" value="${pedido.observacao}" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/PedidoController">
                    
                            <input type="hidden" name="id_pedido" value="${pedido.id_pedido}" />
                            <input type="hidden" name="data_hora_pedido" value="${pedido.data_hora_pedido}" />
                            <input type="hidden" name="nome_cliente" value="${pedido.nome_cliente}" />
                            <input type="hidden" name="telefone_cliente" value="${pedido.telefone_cliente}" />
                            <input type="hidden" name="endereco_entrega" value="${pedido.endereco_entrega}" />
                            <input type="hidden" name="status_pedido" value="${pedido.status_pedido}" />
                            <input type="hidden" name="valor_total" value="${pedido.valor_total}" />
                            <input type="hidden" name="forma_pagamento" value="${pedido.forma_pagamento}" />
                            <input type="hidden" name="observacao" value="${pedido.observacao}" />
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
    <script src="${pageContext.request.contextPath}/js/pedidoFormatacao.js" ></script>
    <script src="${pageContext.request.contextPath}/js/timeStamp.js" ></script>

</body>
</html>
