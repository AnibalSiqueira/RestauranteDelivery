<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<DOCTYPE html>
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
            Cadastro Compra
        </h1>

        <div class="main-form">
            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraController">

                <input type="hidden" name="opcao" value="${opcao}" />
                <input type="hidden" name="id_compra" value="${id_compra}" />

                <p>
                    <label>Fornecedor: </label>
                    <select name="id_fornecedor">
                      <c:forEach var="fornecedor" items="${listaFornecedor}">
                        <c:choose>
                          <c:when test="${fornecedor.id_fornecedor eq id_fornecedor}">
                            <option selected value="${fornecedor.id_fornecedor}">${fornecedor.razao_social_fornecedor}</option>
                          </c:when>
                          <c:otherwise>
                            <option value="${fornecedor.id_fornecedor}">${fornecedor.razao_social_fornecedor}</option>
                          </c:otherwise>
                        </c:choose>
                      </c:forEach>
                    </select>
                </p>

                <p>
                    <label>Data da compra: </label>
                    <input id="data_compra" type="text" name="data_compra" value="${data_compra}" size="40" required />
                </p>

                <p>
                    <label>Valor total: </label>
                    <input type="text" name="valor_total" value="${valor_total}" size="40" required />
                </p>

                <p>
                    <label>Numero da nota fiscal: </label>
                    <input type="text" name="numero_nota_fiscal" value="${numero_nota_fiscal}" size="60" required />
                </p>

                <p>
                    <label>Status da compra: </label>
                    <select name="status_compra">
                        <option value="pendente">Pendente</option>
                        <option value="pago">Pago</option>
                        <option value="parcelando">Parcelando</option>
                        <option value="cancelado">Cancelado</option>
                    </select>
                </p>

                <input type="submit" value="Salvar" name="Salvar" class="btn btn-success" />

            </form>

            <form id="cadastroForm" name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraController">

                <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                <input type="hidden" name="opcao" value="cancelar" />

            </form>
        </div>

        <h2>
            ${mensagem}
        </h2>

        <table border="2" class="tabled">
        
            <c:if test="${not empty listaCompra}">
                <tr>
                    <th>CÓDIGO</th>
                    <th>CÓDIGO FORNECEDOR</th>
                    <th>DATA DA COMPRA</th>
                    <th>VALOR TOTAL</th>
                    <th>NUMERO DA NOTA FISCAL</th>
                    <th>STATUS DA COMPRA</th>
                    <th>ALTERAR</th>
                    <th>EXCLUIR</th>
                </tr>
            </c:if>
        
            <c:forEach var="compra" items="${listaCompra}">
                <tr>
                    <td>${compra.id_compra}</td>
                    <td>${compra.id_fornecedor}</td>
                    <td>${compra.data_compra}</td>
                    <td>${compra.valor_total}</td>
                    <td>${compra.numero_nota_fiscal}</td>
                    <td>${compra.status_compra}</td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraController">

                            <input type="hidden" value="${compra.id_compra}" name="id_compra" /> 
                            <input type="hidden" value="${compra.id_fornecedor}" name="id_fornecedor" /> 
                            <input type="hidden" value="${compra.data_compra}" name="data_compra" />
                            <input type="hidden" value="${compra.valor_total}" name="valor_total" />
                            <input type="hidden" value="${compra.numero_nota_fiscal}" name="numero_nota_fiscal" />
                            <input type="hidden" value="${compra.status_compra}" name="status_compra" />
                            <input type="hidden" name="opcao" value="confirmarAlterar" />
                    
                            <button type="submit">Alterar</button>
                    
                        </form>
                    
                    </td>
                    <td>
                        <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/CompraController">
                    
                            <input type="hidden" value="${compra.id_compra}" name="id_compra" /> 
                            <input type="hidden" value="${compra.id_fornecedor}" name="id_fornecedor" /> 
                            <input type="hidden" value="${compra.data_compra}" name="data_compra" />
                            <input type="hidden" value="${compra.valor_total}" name="valor_total" />
                            <input type="hidden" value="${compra.numero_nota_fiscal}" name="numero_nota_fiscal" />
                            <input type="hidden" value="${compra.status_compra}" name="status_compra" />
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
    <script src="${pageContext.request.contextPath}/js/timeStamp.js" ></script>
    <%--<script src="${pageContext.request.contextPath}/js/compraFormatação.js" ></script> --%>

</body>

</html>
