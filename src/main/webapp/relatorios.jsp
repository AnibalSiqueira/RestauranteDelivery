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

    <title>Relatórios Gerenciais - Restaurante Delivery</title>

    <!-- Favicon -->
    <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />

</head>

<body>
    <%@ include file="menu.jsp" %>

    <div class="right-panel">
        <h1>
            Relatórios Gerenciais
        </h1>

        <div class="main-form">
            <c:if test="${not empty erro}">
                <div class="alert alert-danger">${erro}</div>
            </c:if>
            <c:if test="${not empty sucesso}">
                <div class="alert alert-success">${sucesso}</div>
            </c:if>

            <p class="text-center mb-3">
                Selecione um relatório abaixo e o formato de exportação.
            </p>

            <c:forEach var="report" items="${reportes}" varStatus="status">
                <div class="row mb-3">
                    <div class="col-md-8">
                        <label><strong>${report}</strong></label>
                    </div>
                    <div class="col-md-4">
                        <div class="d-flex gap-2">
                            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioController?acao=gerar&formato=jasperPDF&relatorio=${status.index + 1}"
                               class="btn btn-sm btn-primary flex-1">PDF (Jasper)</a>
                            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioController?acao=gerar&formato=jasperExcel&relatorio=${status.index + 1}"
                               class="btn btn-sm btn-success flex-1">Excel (Jasper)</a>
                            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioController?acao=gerar&formato=programaticoPDF&relatorio=${status.index + 1}"
                               class="btn btn-sm btn-outline-secondary flex-1">PDF (Prog.)</a>
                            <a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioController?acao=gerar&formato=programaticoExcel&relatorio=${status.index + 1}"
                               class="btn btn-sm btn-outline-success flex-1">Excel (Prog.)</a>
                        </div>
                    </div>
                </div>
            </c:forEach>

            <div class="mt-4 text-center">
                <a href="${pageContext.request.contextPath}/AdminUserSpace.jsp" class="btn btn-outline-dark">Voltar ao menu</a>
            </div>
        </div>
    </div>

    <!-- JS -->
    <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js"></script>

</body>
</html>
