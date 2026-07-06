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
            Cadastro Movimentação Financeira
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MovimentacaoFinanceiraController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_movimentacao" value="${id_movimentacao}" />

                <p>
                    <label>Data e hora: </label>
                    <input type="datetime-local" name="data_hora_movimentacao" value="${data_hora_movimentacao}" required />
                </p>

                <p>
                    <label>Tipo de movimentação: </label>
                    <select name="tipo_movimentacao">
                        <option value="entrada">Entrada</option>
                        <option value="saida">Saída</option>
                    </select>
                </p>

                <p>
                    <label>Valor: </label>
                    <input type="number" step="0.01" name="valor" value="${valor}" size="40" required />
                </p>

                <p>
                    <label>Descrição: </label>
                    <textarea rows="3" name="descricao" size="60">${descricao}</textarea>
                </p>

                <p>
                    <label>Pedido: </label>
                    <select name="id_pedido">
                        <option value="0">Nenhum</option>
                        <c:forEach var="pedido" items="${listaPedidos}">
                            <c:choose>
                                <c:when test="${pedido.id_pedido eq id_pedido}">
                                    <option selected value="${pedido.id_pedido}">${pedido.id_pedido} - ${pedido.nome_cliente}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${pedido.id_pedido}">${pedido.id_pedido} - ${pedido.nome_cliente}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <p>
                    <label>Compra: </label>
                    <select name="id_compra">
                        <option value="0">Nenhuma</option>
                        <c:forEach var="compra" items="${listaCompras}">
                            <c:choose>
                                <c:when test="${compra.id_compra eq id_compra}">
                                    <option selected value="${compra.id_compra}">${compra.id_compra} - ${compra.fornecedor != null ? compra.fornecedor.razao_social_fornecedor : ''}</option>
                                </c:when>
                                <c:otherwise>
                                    <option value="${compra.id_compra}">${compra.id_compra} - ${compra.fornecedor != null ? compra.fornecedor.razao_social_fornecedor : ''}</option>
                                </c:otherwise>
                            </c:choose>
                        </c:forEach>
                    </select>
                </p>

                <p>
                    <label>Forma de pagamento: </label>
                    <select name="forma_pagamento">
                        <option value="cartao-debito">Cartão - débito</option>
                        <option value="cartao-credito">Cartão - crédito</option>
                        <option value="dinheiro">Dinheiro</option>
                        <option value="pix">Pix</option>
                        <option value="boleto">Boleto</option>
                        <option value="transferencia">Transferência</option>
                    </select>
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />

            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MovimentacaoFinanceiraController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaMovimentacoes}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>DATA/HORA</th>
                    <th>TIPO</th>
                    <th>VALOR</th>
                    <th>DESCRIÇÃO</th>
                    <th>PEDIDO</th>
                    <th>COMPRA</th>
                    <th>FORMA PAGAMENTO</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="movimentacao" items="${listaMovimentacoes}">
                <tr>
                    <td>${movimentacao.id_movimentacao}</td>
                    <td>${movimentacao.data_hora_movimentacao}</td>
                    <td>${movimentacao.tipo_movimentacao}</td>
                    <td>${movimentacao.valor}</td>
                    <td>${movimentacao.descricao}</td>
                    <td>${movimentacao.pedido != null ? movimentacao.pedido.id_pedido : ''}</td>
                    <td>${movimentacao.compra != null ? movimentacao.compra.id_compra : ''}</td>
                    <td>${movimentacao.forma_pagamento}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MovimentacaoFinanceiraController">

                            <input type="hidden" value="${movimentacao.id_movimentacao}" name="id_movimentacao" /> 
                            <input type="hidden" value="${movimentacao.data_hora_movimentacao}" name="data_hora_movimentacao" /> 
                            <input type="hidden" value="${movimentacao.tipo_movimentacao}" name="tipo_movimentacao" />
                            <input type="hidden" value="${movimentacao.valor}" name="valor" />
                            <input type="hidden" value="${movimentacao.descricao}" name="descricao" />
                            <input type="hidden" value="${movimentacao.pedido != null ? movimentacao.pedido.id_pedido : '0'}" name="id_pedido" />
                            <input type="hidden" value="${movimentacao.compra != null ? movimentacao.compra.id_compra : '0'}" name="id_compra" />
                            <input type="hidden" value="${movimentacao.forma_pagamento}" name="forma_pagamento" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/MovimentacaoFinanceiraController">
                    
                            <input type="hidden" value="${movimentacao.id_movimentacao}" name="id_movimentacao" /> 
                            <input type="hidden" value="${movimentacao.data_hora_movimentacao}" name="data_hora_movimentacao" /> 
                            <input type="hidden" value="${movimentacao.tipo_movimentacao}" name="tipo_movimentacao" />
                            <input type="hidden" value="${movimentacao.valor}" name="valor" />
                            <input type="hidden" value="${movimentacao.descricao}" name="descricao" />
                            <input type="hidden" value="${movimentacao.pedido != null ? movimentacao.pedido.id_pedido : '0'}" name="id_pedido" />
                            <input type="hidden" value="${movimentacao.compra != null ? movimentacao.compra.id_compra : '0'}" name="id_compra" />
                            <input type="hidden" value="${movimentacao.forma_pagamento}" name="forma_pagamento" />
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