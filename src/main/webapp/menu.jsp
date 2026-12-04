<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<div class="left-panel">
            <div class="top-section">
                <img src="${pageContext.request.contextPath}/images/tudiminas_logo_alt.svg" alt="The title tudiminas beside a steaming ceramic pot" />
            </div>

            <div class="line"></div>
            
            <div class="middle-section">
                <label for="operacao">Operação</label>
                <nav class="side-menu" id="operacao">
                        <ul class="column-menu">
                            <li class="dropdown">
                                <a class="dropdown-toggle" data-bs-toggle="collapse" data-bs-target="#cadastroMenu" href="#" aria-expanded="false">
                                    Cadastro
                                </a>
                                <ul class="dropdown-menu collapse" id="cadastroMenu">
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/FornecedorController?opcao=cancelar" class="dropdown-item">Fornecedores</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ClienteController?opcao=cancelar" class="dropdown-item">Clientes</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/IngredienteController?opcao=cancelar" class="dropdown-item">Ingredientes</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ProdutoController?opcao=cancelar" class="dropdown-item">Produtos</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/SemiProdutoController?opcao=cancelar" class="dropdown-item">Semi-Produtos</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController?opcao=novaTransacao&tipo=compra" class="dropdown-item">Transação Comercial (Compra)</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/TransacaoComercialController?opcao=novaTransacao&tipo=venda" class="dropdown-item">Transação Comercial (Venda)</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ReceitaController?opcao=cancelar" class="dropdown-item">Receitas</a></li>
                                    <li><a href="${pageContext.request.contextPath}${URL_BASE}/ReceitaIngredienteController?opcao=cancelar" class="dropdown-item">Itens Receita</a></li>
                                </ul>
                            </li>
                            <li><a href="">Resumo do dia</a></li>
                            <li><a href="">Pedidos</a></li>
                            <li><a href="">Abertura/Fechamento</a></li>
                        </ul>
                </nav>

                <label for="gestao">Gestão</label>
                <nav class="side-menu" id="gestao">
                    <ul class="column-menu">
                        <li><a href="#">Estoque</a></li>
                        <li><a href="${pageContext.request.contextPath}${URL_BASE}/RelatorioController?acao=listar">Relatórios</a></li>
                        <li><a href="#">Funcionários</a></li>
                    </ul>
                </nav>

                <label for="administracao">Administração</label>
                <nav class="side-menu" id="administracao">
                    <ul class="column-menu">
                        <li><a href="#">Financeiro</a></li>
                        <li><a href="#">Configurações</a></li>
                        <li><a href="#">Usuários e acessos</a></li>
                        <li><a href="#">Logs do sistema</a></li>
                    </ul>
                </nav>
            </div>
            
            <div class="line"></div>
            
            <div class="bottom-section">
            </div>
        </div>
