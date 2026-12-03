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

        <title>Restaurante Delivery - Transação Comercial</title>

        <!-- Favicon -->
        <link rel="icon" type="image/svg+xml" href="${pageContext.request.contextPath}/images/tudiminas_icon.svg" />

        <style>
        .item-row {
            display: flex;
            gap: 10px;
            margin-bottom: 10px;
            align-items: center;
            flex-wrap: wrap;
        }
        .item-row select, .item-row input {
            flex: 1;
            min-width: 150px;
        }
        .item-row .btn-remove {
            flex: 0 0 auto;
        }
        .items-container {
            border: 1px solid #ddd;
            padding: 15px;
            border-radius: 5px;
            background-color: #f9f9f9;
            margin-bottom: 20px;
        }
        .total-row {
            font-weight: bold;
            font-size: 1.1em;
            text-align: right;
            margin-top: 10px;
        }
        .tipo-badge {
            display: inline-block;
            padding: 2px 8px;
            border-radius: 3px;
            font-size: 0.85em;
            font-weight: bold;
        }
        .tipo-compra { background-color: #e3f2fd; color: #1565c0; }
        .tipo-venda { background-color: #e8f5e9; color: #2e7d32; }
    </style>
    </head>
    <body>
        <%@ include file="menu.jsp" %>

        <div class="right-panel">
            <h1>
                Cadastro de Transação Comercial
                <span class="tipo-badge tipo-${tipo_transacao}">${tipo_transacao == 'compra' ? 'COMPRA (Entrada)' : 'VENDA (Saída)'}</span>
            </h1>

            <div class="main-form">
                <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController">

                    <input type="hidden" name="opcao" value="${opcao}" />
                    <input type="hidden" name="id_transacao" value="${id_transacao}" />

                    <div class="row mb-3">
                        <div class="col-md-6">
                            <label>Tipo de Transação:</label>
                            <select name="tipo_transacao" class="form-select" id="selectTipoTransacao">
                                <c:choose>
                                    <c:when test="${tipo_transacao eq 'compra'}">
                                        <option value="compra" selected>Compra (Entrada - Fornecedor)</option>
                                        <option value="venda">Venda (Saída - Cliente)</option>
                                    </c:when>
                                    <c:otherwise>
                                        <option value="compra">Compra (Entrada - Fornecedor)</option>
                                        <option value="venda" selected>Venda (Saída - Cliente)</option>
                                    </c:otherwise>
                                </c:choose>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label>Fornecedor / Cliente:</label>
                            <c:choose>
                                <c:when test="${tipo_transacao eq 'compra'}">
                                    <select name="id_parte_relacionada" class="form-select" required id="selectFornecedor">
                                        <option value="">Selecione o fornecedor</option>
                                        <c:forEach var="fornecedor" items="${listaFornecedores}">
                                            <c:choose>
                                                <c:when test="${fornecedor.id_fornecedor eq id_parte_relacionada}">
                                                    <option selected value="${fornecedor.id_fornecedor}">${fornecedor.razao_social_fornecedor}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${fornecedor.id_fornecedor}">${fornecedor.razao_social_fornecedor}</option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </c:when>
                                <c:otherwise>
                                    <select name="id_parte_relacionada" class="form-select" id="selectCliente">
                                        <option value="">Selecione o cliente (opcional)</option>
                                        <c:forEach var="cliente" items="${listaClientes}">
                                            <c:choose>
                                                <c:when test="${cliente.id_cliente eq id_parte_relacionada}">
                                                    <option selected value="${cliente.id_cliente}">${cliente.nome_cliente}</option>
                                                </c:when>
                                                <c:otherwise>
                                                    <option value="${cliente.id_cliente}">${cliente.nome_cliente}</option>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:forEach>
                                    </select>
                                </c:otherwise>
                            </c:choose>
                        </div>
                    </div>

                    <div class="row mb-3">
                        <div class="col-md-4">
                            <label>Data da Transação:</label>
                            <input type="datetime-local" name="data_transacao" class="form-control" value="${data_transacao}" required />
                        </div>
                        <div class="col-md-4">
                            <label>Número do Documento:</label>
                            <input type="text" name="numero_documento" class="form-control" value="${numero_documento}" placeholder="Nota Fiscal / Nº Pedido" required />
                        </div>
                        <div class="col-md-4">
                            <label>Status:</label>
                            <select name="status_transacao" class="form-select" required>
                                <c:choose>
                                    <c:when test="${tipo_transacao eq 'compra'}">
                                        <option value="pendente" ${status_transacao == 'pendente' ? 'selected' : ''}>Pendente</option>
                                        <option value="pago" ${status_transacao == 'pago' ? 'selected' : ''}>Pago</option>
                                        <option value="parcelando" ${status_transacao == 'parcelando' ? 'selected' : ''}>Parcelando</option>
                                        <option value="cancelado" ${status_transacao == 'cancelado' ? 'selected' : ''}>Cancelado</option>
                                    </c:when>
                                    <c:otherwise>
                                        <option value="pendente" ${status_transacao == 'pendente' ? 'selected' : ''}>Pendente</option>
                                        <option value="confirmado" ${status_transacao == 'confirmado' ? 'selected' : ''}>Confirmado</option>
                                        <option value="preparando" ${status_transacao == 'preparando' ? 'selected' : ''}>Preparando</option>
                                        <option value="entregue" ${status_transacao == 'entregue' ? 'selected' : ''}>Entregue</option>
                                        <option value="cancelado" ${status_transacao == 'cancelado' ? 'selected' : ''}>Cancelado</option>
                                    </c:otherwise>
                                </c:choose>
                            </select>
                        </div>
                    </div>

                    <div class="row mb-3">
                        <div class="col-md-6">
                            <label>Forma de Pagamento:</label>
                            <select name="forma_pagamento" class="form-select">
                                <option value="dinheiro" ${forma_pagamento == 'dinheiro' ? 'selected' : ''}>Dinheiro</option>
                                <option value="pix" ${forma_pagamento == 'pix' ? 'selected' : ''}>Pix</option>
                                <option value="cartao-debito" ${forma_pagamento == 'cartao-debito' ? 'selected' : ''}>Cartão Débito</option>
                                <option value="cartao-credito" ${forma_pagamento == 'cartao-credito' ? 'selected' : ''}>Cartão Crédito</option>
                                <option value="boleto" ${forma_pagamento == 'boleto' ? 'selected' : ''}>Boleto</option>
                                <option value="transferencia" ${forma_pagamento == 'transferencia' ? 'selected' : ''}>Transferência</option>
                            </select>
                        </div>
                        <div class="col-md-6">
                            <label>Observações:</label>
                            <textarea name="observacao" class="form-control" rows="2">${observacao}</textarea>
                        </div>
                    </div>

                    <!-- Seção de Itens -->
                    <div class="items-container">
                        <div class="d-flex justify-content-between align-items-center mb-3">
                            <h4>Itens da Transação</h4>
                            <button type="button" class="btn btn-sm btn-outline-primary" data-bs-toggle="modal" data-bs-target="#modalAdicionarItem">
                                + Adicionar Item
                            </button>
                        </div>

                        <c:if test="${not empty itensTemp}">
                            <div id="listaItens">
                                <c:forEach var="item" items="${itensTemp}" varStatus="status">
                                    <div class="item-row p-2 border-bottom">
                                        <input type="hidden" name="id_produto_ingrediente" value="${item.id_produto_ingrediente}" />
                                        <input type="hidden" name="tipo_item" value="${item.tipo_item}" />
                                        <input type="hidden" name="quantidade" value="${item.quantidade}" />
                                        <input type="hidden" name="unidade_medida" value="${item.unidade_medida}" />
                                        <input type="hidden" name="preco_unitario" value="${item.preco_unitario}" />

                                        <div style="flex: 2; min-width: 200px;">
                                            <strong>${item.tipo_item == 'produto' ? 'Produto' : 'Ingrediente'}:</strong>
                                            ${item.produto != null ? item.produto.nome_produto : (item.ingrediente != null ? item.ingrediente.nome_ingrediente : item.id_produto_ingrediente)}
                                        </div>
                                        <div style="flex: 1; min-width: 100px;">
                                            <strong>Qtd:</strong> ${item.quantidade} ${item.unidade_medida}
                                        </div>
                                        <div style="flex: 1; min-width: 120px;">
                                            <strong>Preço Unit:</strong> R$ ${item.preco_unitario}
                                        </div>
                                        <div style="flex: 1; min-width: 120px;">
                                            <strong>Subtotal:</strong> R$ ${(item.quantidade != null ? item.quantidade : 0) * (item.preco_unitario != null ? item.preco_unitario : 0)}
                                        </div>
                                        <button type="button" class="btn btn-sm btn-danger btn-remove" onclick="removerItem(${status.index})">
                                            Remover
                                        </button>
                                    </div>
                                </c:forEach>
                            </div>

                            <div class="total-row">
                                Total: R$
                                <c:set var="total" value="0"/>
                                <c:forEach var="item" items="${itensTemp}">
                                    <c:set var="qtd" value="${item.quantidade != null ? item.quantidade : 0}"/>
                                    <c:set var="preco" value="${item.preco_unitario != null ? item.preco_unitario : 0}"/>
                                    <c:set var="total" value="${total + (qtd * preco)}"/>
                                </c:forEach>
                                ${total}
                                <input type="hidden" name="valor_total" value="${total}" />
                            </div>
                        </c:if>

                        <c:if test="${empty itensTemp}">
                            <div class="text-center text-muted py-4">
                                Nenhum item adicionado. Clique em "Adicionar Item" para começar.
                            </div>
                        </c:if>
                    </div>

                    <div class="d-flex gap-2">
                        <input type="submit" value="Salvar Transação" name="Salvar" class="btn btn-success" />
                    </div>

                </form>

                <form name="cadastroForm" method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController">
                    <input type="submit" value="Cancelar" name="opcao" class="btn btn-danger" />
                    <input type="hidden" name="opcao" value="cancelar" />
                </form>
            </div>

            <h2>${mensagem}</h2>

            <!-- Modal Adicionar Item -->
            <div class="modal fade" id="modalAdicionarItem" tabindex="-1" aria-hidden="true">
                <div class="modal-dialog modal-lg">
                    <div class="modal-content">
                        <div class="modal-header">
                            <h5 class="modal-title">Adicionar Item</h5>
                            <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                        </div>
                        <form method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController">
                            <input type="hidden" name="opcao" value="adicionarItem" />
                            <input type="hidden" name="id_transacao" value="${id_transacao}" />
                            <input type="hidden" name="tipo_transacao" value="${tipo_transacao}" />
                            <input type="hidden" name="id_parte_relacionada" value="${id_parte_relacionada}" />
                            <input type="hidden" name="data_transacao" value="${data_transacao}" />
                            <input type="hidden" name="numero_documento" value="${numero_documento}" />
                            <input type="hidden" name="status_transacao" value="${status_transacao}" />
                            <input type="hidden" name="forma_pagamento" value="${forma_pagamento}" />
                            <input type="hidden" name="observacao" value="${observacao}" />
                            <input type="hidden" name="opcaoForm" value="${opcao}" />

                            <div class="modal-body">
                                <div class="mb-3">
                                    <label>Tipo do Item:</label>
                                    <select name="tipo_item" class="form-select" id="selectTipoItem" onchange="atualizarListaItens()">
                                        <c:choose>
                                            <c:when test="${tipo_transacao eq 'compra'}">
                                                <option value="ingrediente" selected>Ingrediente (Compra)</option>
                                                <option value="produto">Produto (Revenda)</option>
                                            </c:when>
                                            <c:otherwise>
                                                <option value="produto" selected>Produto (Venda)</option>
                                                <option value="ingrediente">Ingrediente (Uso Interno)</option>
                                            </c:otherwise>
                                        </c:choose>
                                    </select>
                                </div>

                                <div class="mb-3" id="divProduto" style="display: none;">
                                    <label>Produto:</label>
                                    <select name="id_produto_ingrediente" class="form-select" required id="selectProduto" onchange="preencherPrecoProduto()">
                                        <option value="">Selecione o produto</option>
                                        <c:forEach var="produto" items="${listaProdutos}">
                                            <option value="${produto.id_produto}" data-preco="${produto.preco_venda}" data-unidade="UN">${produto.nome_produto} - R$ ${produto.preco_venda}</option>
                                        </c:forEach>
                                    </select>
                                </div>

                                <div class="mb-3" id="divIngrediente">
                                    <label>Ingrediente:</label>
                                    <select name="id_produto_ingrediente" class="form-select" required id="selectIngrediente" onchange="preencherPrecoIngrediente()">
                                        <option value="">Selecione o ingrediente</option>
                                        <c:forEach var="ingrediente" items="${listaIngredientes}">
                                            <option value="${ingrediente.id_ingrediente}" data-preco="${ingrediente.custo_unitario}" data-unidade="${ingrediente.unidade_medida}">${ingrediente.nome_ingrediente} - ${ingrediente.unidade_medida}</option>
                                        </c:forEach>
                                    </select>
                                </div>

                                <div class="row">
                                    <div class="col-md-4 mb-3">
                                        <label>Quantidade:</label>
                                        <input type="number" step="0.01" name="quantidade" class="form-control" value="1" required />
                                    </div>
                                    <div class="col-md-4 mb-3">
                                        <label>Unidade de Medida:</label>
                                        <input type="text" name="unidade_medida" class="form-control" value="UN" required />
                                    </div>
                                    <div class="col-md-4 mb-3">
                                        <label>Preço Unitário:</label>
                                        <input type="number" step="0.01" name="preco_unitario" class="form-control" value="0.00" required />
                                    </div>
                                </div>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
                                <button type="submit" class="btn btn-primary">Adicionar</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>

            <!-- Lista de Transações -->
            <table border="2" class="tabled">
                <c:if test="${not empty listaTransacoes}">
                    <tr>
                        <th>CÓDIGO</th>
                        <th>TIPO</th>
                        <th>FORNECEDOR/CLIENTE</th>
                        <th>DATA</th>
                        <th>VALOR TOTAL</th>
                        <th>DOCUMENTO</th>
                        <th>STATUS</th>
                        <th>PAGAMENTO</th>
                        <th>ITENS</th>
                        <th>ALTERAR</th>
                        <th>EXCLUIR</th>
                    </tr>
                </c:if>

                <c:forEach var="transacao" items="${listaTransacoes}">
                    <tr>
                        <td>${transacao.id_transacao}</td>
                        <td>
                            <span class="tipo-badge tipo-${transacao.tipo_transacao}">${transacao.tipo_transacao == 'compra' ? 'COMPRA' : 'VENDA'}</span>
                        </td>
                        <td>
                            <c:choose>
                                <c:when test="${transacao.tipo_transacao == 'compra'}">
                                    ${transacao.fornecedor != null ? transacao.fornecedor.razao_social_fornecedor : (transacao.id_parte_relacionada != null ? transacao.id_parte_relacionada : '')}
                                </c:when>
                                <c:otherwise>
                                    <c:choose>
                                        <c:when test="${transacao.id_parte_relacionada != null}">
                                            ${transacao.id_parte_relacionada}
                                        </c:when>
                                        <c:otherwise>
                                            <span class="text-muted">Sem cliente</span>
                                        </c:otherwise>
                                    </c:choose>
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>${transacao.data_transacao}</td>
                        <td>R$ ${transacao.valor_total}</td>
                        <td>${transacao.numero_documento}</td>
                        <td>${transacao.status_transacao}</td>
                        <td>${transacao.forma_pagamento}</td>
                        <td>${transacao.itens != null ? transacao.itens.size() : 0} item(s)</td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController">
                                <input type="hidden" value="${transacao.id_transacao}" name="id_transacao" />
                                <input type="hidden" name="opcao" value="confirmarAlterar" />
                                <button type="submit" class="btn btn-sm btn-warning">Alterar</button>
                            </form>
                        </td>
                        <td>
                            <form name="cadastro" method="get" action="${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController">
                                <input type="hidden" value="${transacao.id_transacao}" name="id_transacao" />
                                <input type="hidden" name="opcao" value="confirmarExcluir"/>
                                <button type="submit" class="btn btn-sm btn-danger">Excluir</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </div>

        <!-- JS -->
        <script src="${pageContext.request.contextPath}/js/bootstrap-js/bootstrap.bundle.js"></script>
        <script>
        function atualizarListaItens() {
            const tipo = document.getElementById('selectTipoItem').value;
            const divProduto = document.getElementById('divProduto');
            const divIngrediente = document.getElementById('divIngrediente');
            const selectProduto = document.getElementById('selectProduto');
            const selectIngrediente = document.getElementById('selectIngrediente');

            if (tipo === 'produto') {
                divProduto.style.display = 'block';
                divIngrediente.style.display = 'none';
                selectProduto.disabled = false;
                selectIngrediente.disabled = true;
            } else {
                divProduto.style.display = 'none';
                divIngrediente.style.display = 'block';
                selectProduto.disabled = true;
                selectIngrediente.disabled = false;
            }
        }

        function handleTipoTransacaoChange() {
            const tipo = document.getElementById('selectTipoTransacao').value;
            const form = document.forms['cadastro'];
            const opcaoInput = form.querySelector('input[name="opcao"]');
            
            // Salvar a opção original
            const originalOpcao = opcaoInput.value;
            
            // Temporariamente mudar para novaTransacao para recarregar a página com o novo tipo
            opcaoInput.value = 'novaTransacao';
            form.submit();
        }

        function removerItem(index) {
            const form = document.createElement('form');
            form.method = 'get';
            form.action = '${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController';

            const opcao = document.createElement('input');
            opcao.type = 'hidden';
            opcao.name = 'opcao';
            opcao.value = 'removerItem';
            form.appendChild(opcao);

            const itemIndex = document.createElement('input');
            itemIndex.type = 'hidden';
            itemIndex.name = 'itemIndex';
            itemIndex.value = index;
            form.appendChild(itemIndex);

            // Preservar dados atuais
            const fields = ['tipo_transacao', 'id_parte_relacionada', 'data_transacao', 'numero_documento', 'status_transacao', 'forma_pagamento', 'observacao', 'id_transacao', 'opcao'];
            fields.forEach(field => {
                const input = document.createElement('input');
                input.type = 'hidden';
                input.name = field;
                input.value = document.querySelector('[name="' + field + '"]')?.value || '';
                form.appendChild(input);
            });

            document.body.appendChild(form);
            form.submit();
        }

        // Inicializar modal e event listeners
        document.addEventListener('DOMContentLoaded', function() {
            atualizarListaItens();
            
            // Handler para mudança de tipo de transação
            const selectTipoTransacao = document.getElementById('selectTipoTransacao');
            if (selectTipoTransacao) {
                selectTipoTransacao.addEventListener('change', handleTipoTransacaoChange);
            }
        });

        // Auto-preencher preço e unidade ao selecionar produto
        function preencherPrecoProduto() {
            const select = document.getElementById('selectProduto');
            const selectedOption = select.options[select.selectedIndex];
            if (selectedOption && selectedOption.value) {
                const preco = selectedOption.getAttribute('data-preco');
                const unidade = selectedOption.getAttribute('data-unidade');
                document.querySelector('[name="preco_unitario"]').value = preco;
                document.querySelector('[name="unidade_medida"]').value = unidade;
            }
        }

        // Auto-preencher preço e unidade ao selecionar ingrediente
        function preencherPrecoIngrediente() {
            const select = document.getElementById('selectIngrediente');
            const selectedOption = select.options[select.selectedIndex];
            if (selectedOption && selectedOption.value) {
                const preco = selectedOption.getAttribute('data-preco');
                const unidade = selectedOption.getAttribute('data-unidade');
                document.querySelector('[name="preco_unitario"]').value = preco;
                document.querySelector('[name="unidade_medida"]').value = unidade;
            }
        }
    </script>
    </body>
</html>
