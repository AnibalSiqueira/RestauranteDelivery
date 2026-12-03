package com.tudiminas.controller;

import com.tudiminas.model.dao.TransacaoComercialDao;
import com.tudiminas.model.dao.ItensTransacaoDao;
import com.tudiminas.model.dao.FornecedorDao;
import com.tudiminas.model.dao.ProdutoDao;
import com.tudiminas.model.dao.IngredienteDao;
import com.tudiminas.model.dao.ClienteDao;
import com.tudiminas.model.entity.TransacaoComercial;
import com.tudiminas.model.entity.ItensTransacao;
import com.tudiminas.model.entity.Fornecedor;
import com.tudiminas.model.entity.Produto;
import com.tudiminas.model.entity.Ingrediente;
import com.tudiminas.model.entity.Cliente;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/TransacaoComercialController")
public class TransacaoComercialController extends HttpServlet {

    private TransacaoComercialDao objTransacaoDao;
    private ItensTransacaoDao objItensTransacaoDao;
    private FornecedorDao objFornecedorDao;
    private ProdutoDao objProdutoDao;
    private IngredienteDao objIngredienteDao;
    private ClienteDao objClienteDao;

    @Override
    public void init() throws ServletException {
        this.objTransacaoDao = new TransacaoComercialDao();
        this.objItensTransacaoDao = new ItensTransacaoDao();
        this.objFornecedorDao = new FornecedorDao();
        this.objProdutoDao = new ProdutoDao();
        this.objIngredienteDao = new IngredienteDao();
        this.objClienteDao = new ClienteDao();
    }

    @Override
    public void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros escalares lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_transacao = rq.getParameter("id_transacao");
            String tipo_transacao = rq.getParameter("tipo_transacao");
            String id_parte_relacionada = rq.getParameter("id_parte_relacionada");
            String data_transacao = rq.getParameter("data_transacao");
            String valor_total = rq.getParameter("valor_total");
            String numero_documento = rq.getParameter("numero_documento");
            String status_transacao = rq.getParameter("status_transacao");
            String forma_pagamento = rq.getParameter("forma_pagamento");
            String observacao = rq.getParameter("observacao");

            // Itens (arrays) - ja vem do request, portanto thread-safe
            String[] id_produto_ingrediente = rq.getParameterValues("id_produto_ingrediente");
            String[] tipo_item = rq.getParameterValues("tipo_item");
            String[] quantidade = rq.getParameterValues("quantidade");
            String[] unidade_medida = rq.getParameterValues("unidade_medida");
            String[] preco_unitario = rq.getParameterValues("preco_unitario");

            switch (opcao) {

                case "cadastrar":
                    cadastrar(rq, rp, tipo_transacao, id_parte_relacionada, data_transacao,
                        numero_documento, status_transacao, forma_pagamento, observacao);
                    break;
                case "confirmarAlterar":
                    alterar(rq, rp, id_transacao);
                    break;
                case "executarAlterar":
                    executarAlterar(rq, rp, id_transacao, tipo_transacao, id_parte_relacionada,
                        data_transacao, numero_documento, status_transacao, forma_pagamento, observacao,
                        id_produto_ingrediente, tipo_item, quantidade, unidade_medida, preco_unitario);
                    break;
                case "confirmarExcluir":
                    excluir(rq, rp, id_transacao);
                    break;
                case "executarExcluir":
                    executarExcluir(rq, rp, id_transacao);
                    break;
                case "cancelar":
                    cancelar(rq, rp);
                    break;
                case "novaTransacao":
                    novaTransacao(rq, rp, tipo_transacao, id_parte_relacionada, data_transacao,
                        numero_documento, status_transacao, forma_pagamento, observacao);
                    break;
                case "adicionarItem":
                    adicionarItem(rq, rp);
                    break;
                case "removerItem":
                    removerItem(rq, rp);
                    break;
                default:
                    throw new IllegalArgumentException("Opção inválida: " + opcao);
            }

        } catch (NumberFormatException nfe) {
            rp.getWriter().println("Erro: " + nfe);
        } catch (IllegalArgumentException iae) {
            rp.getWriter().println("Erro: " + iae);
        } catch (Exception e) {
            rp.getWriter().println("Erro inesperado: " + e.getMessage());
        }
    }

    protected void novaTransacao(HttpServletRequest rq, HttpServletResponse rp,
                                 String tipo_transacao, String id_parte_relacionada, String data_transacao,
                                 String numero_documento, String status_transacao, String forma_pagamento,
                                 String observacao)
        throws ServletException, IOException {
        String tipo = tipo_transacao;
        if (tipo == null || tipo.isEmpty()) {
            tipo = "compra";
        }

        // Preservar dados do formulario ao trocar tipo
        rq.setAttribute("opcao", "cadastrar");
        rq.setAttribute("tipo_transacao", tipo);
        rq.setAttribute("id_parte_relacionada", id_parte_relacionada);
        rq.setAttribute("data_transacao", data_transacao != null ? data_transacao : LocalDateTime.now().toString().substring(0, 16));
        rq.setAttribute("numero_documento", numero_documento);
        rq.setAttribute("status_transacao", status_transacao);
        rq.setAttribute("forma_pagamento", forma_pagamento);
        rq.setAttribute("observacao", observacao);
        rq.setAttribute("itensTemp", new ArrayList<ItensTransacao>());
        this.encaminharPagina(rq, rp);
    }

    protected void adicionarItem(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        List<ItensTransacao> itensTemp = (List<ItensTransacao>) rq.getSession().getAttribute("itensTemp");
        if (itensTemp == null) {
            itensTemp = new ArrayList<>();
        }

        ItensTransacao item = new ItensTransacao();
        item.setId_produto_ingrediente(Integer.parseInt(rq.getParameter("id_produto_ingrediente")));
        item.setTipo_item(rq.getParameter("tipo_item"));
        item.setQuantidade(Double.parseDouble(rq.getParameter("quantidade")));
        item.setUnidade_medida(rq.getParameter("unidade_medida"));
        item.setPreco_unitario(Double.parseDouble(rq.getParameter("preco_unitario")));

        if (item.isTipoProduto()) {
            item.setProduto(objProdutoDao.buscarProdutoPorId(item.getId_produto_ingrediente()));
        } else {
            item.setIngrediente(objIngredienteDao.buscarIngredientePorId(item.getId_produto_ingrediente()));
        }

        itensTemp.add(item);
        rq.getSession().setAttribute("itensTemp", itensTemp);

        // Preservar a opcao original (pode ser "cadastrar" ou "executarAlterar")
        String opcao = rq.getParameter("opcaoForm");
        if (opcao == null || opcao.isEmpty()) {
            opcao = "cadastrar";
        }

        // Preservar todos os dados do formulário
        rq.setAttribute("opcao", opcao);
        rq.setAttribute("tipo_transacao", rq.getParameter("tipo_transacao"));
        rq.setAttribute("id_parte_relacionada", rq.getParameter("id_parte_relacionada"));
        rq.setAttribute("data_transacao", rq.getParameter("data_transacao"));
        rq.setAttribute("numero_documento", rq.getParameter("numero_documento"));
        rq.setAttribute("status_transacao", rq.getParameter("status_transacao"));
        rq.setAttribute("forma_pagamento", rq.getParameter("forma_pagamento"));
        rq.setAttribute("observacao", rq.getParameter("observacao"));
        rq.setAttribute("id_transacao", rq.getParameter("id_transacao"));
        rq.setAttribute("itensTemp", itensTemp);

        this.encaminharPagina(rq, rp);
    }

    protected void removerItem(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        List<ItensTransacao> itensTemp = (List<ItensTransacao>) rq.getSession().getAttribute("itensTemp");
        if (itensTemp != null) {
            int index = Integer.parseInt(rq.getParameter("itemIndex"));
            if (index >= 0 && index < itensTemp.size()) {
                itensTemp.remove(index);
            }
        }

        // Preservar a opcao original (pode ser "cadastrar" ou "executarAlterar")
        String opcao = rq.getParameter("opcao");
        if (opcao == null || opcao.isEmpty()) {
            opcao = "cadastrar";
        }

        rq.setAttribute("opcao", opcao);
        rq.setAttribute("tipo_transacao", rq.getParameter("tipo_transacao"));
        rq.setAttribute("id_parte_relacionada", rq.getParameter("id_parte_relacionada"));
        rq.setAttribute("data_transacao", rq.getParameter("data_transacao"));
        rq.setAttribute("numero_documento", rq.getParameter("numero_documento"));
        rq.setAttribute("status_transacao", rq.getParameter("status_transacao"));
        rq.setAttribute("forma_pagamento", rq.getParameter("forma_pagamento"));
        rq.setAttribute("observacao", rq.getParameter("observacao"));
        rq.setAttribute("id_transacao", rq.getParameter("id_transacao"));
        rq.setAttribute("itensTemp", itensTemp);

        this.encaminharPagina(rq, rp);
    }

    protected void cadastrar(HttpServletRequest rq, HttpServletResponse rp,
                             String tipo_transacao, String id_parte_relacionada, String data_transacao,
                             String numero_documento, String status_transacao, String forma_pagamento,
                             String observacao)
        throws ServletException, IOException {
        List<ItensTransacao> itensTemp = (List<ItensTransacao>) rq.getSession().getAttribute("itensTemp");
        if (itensTemp == null || itensTemp.isEmpty()) {
            rq.setAttribute("mensagem", "Adicione pelo menos um item à transação!");
            this.encaminharPagina(rq, rp);
            return;
        }

        TransacaoComercial objTransacao = new TransacaoComercial();
        objTransacao.setTipo_transacao(tipo_transacao);
        if ("venda".equals(tipo_transacao) && (id_parte_relacionada == null || id_parte_relacionada.trim().isEmpty())) {
            objTransacao.setId_parte_relacionada(null);
        } else {
            objTransacao.setId_parte_relacionada(Integer.parseInt(id_parte_relacionada));
        }
        objTransacao.setData_transacao(LocalDateTime.parse(data_transacao));
        objTransacao.setNumero_documento(numero_documento);
        objTransacao.setStatus_transacao(status_transacao);
        objTransacao.setForma_pagamento(forma_pagamento);
        objTransacao.setObservacao(observacao);

        double valorTotal = 0;
        for (ItensTransacao item : itensTemp) {
            valorTotal += item.getQuantidade() * item.getPreco_unitario();
            objTransacao.addItem(item);
        }
        objTransacao.setValor_total(valorTotal);

        int idTransacao = objTransacaoDao.salvarTransacao(objTransacao);
        for (ItensTransacao item : itensTemp) {
            item.setId_transacao(idTransacao);
            objItensTransacaoDao.salvarItemTransacao(item);
        }

        rq.getSession().removeAttribute("itensTemp");
        rq.setAttribute("mensagem", "Transação cadastrada com sucesso!");
        this.encaminharPagina(rq, rp);
    }

    protected void alterar(HttpServletRequest rq, HttpServletResponse rp, String id_transacao)
        throws ServletException, IOException {
        TransacaoComercial transacao = objTransacaoDao.buscarTransacaoPorId(Integer.parseInt(id_transacao));
        rq.setAttribute("opcao", "executarAlterar");
        rq.setAttribute("id_transacao", id_transacao);
        rq.setAttribute("tipo_transacao", transacao.getTipo_transacao());
        rq.setAttribute("id_parte_relacionada", transacao.getId_parte_relacionada() != null ? transacao.getId_parte_relacionada().toString() : "");
        rq.setAttribute("data_transacao", transacao.getData_transacao() != null ? transacao.getData_transacao().toString().substring(0, 16) : "");
        rq.setAttribute("valor_total", transacao.getValor_total());
        rq.setAttribute("numero_documento", transacao.getNumero_documento());
        rq.setAttribute("status_transacao", transacao.getStatus_transacao());
        rq.setAttribute("forma_pagamento", transacao.getForma_pagamento());
        rq.setAttribute("observacao", transacao.getObservacao());
        rq.setAttribute("itensTemp", transacao.getItens());

        // Armazenar itens na sessao para permitir adicionar/remover durante edicao
        rq.getSession().setAttribute("itensTemp", transacao.getItens());

        rq.setAttribute("mensagem", "Edite os dados e clique em salvar");
        this.encaminharPagina(rq, rp);
    }

    protected void executarAlterar(HttpServletRequest rq, HttpServletResponse rp,
                                   String id_transacao, String tipo_transacao, String id_parte_relacionada,
                                   String data_transacao, String numero_documento, String status_transacao,
                                   String forma_pagamento, String observacao,
                                   String[] ids, String[] tipos, String[] qtds, String[] unids, String[] precos)
        throws ServletException, IOException {
        // Durante edicao, os itens vem do request (formulario), nao da sessao
        List<ItensTransacao> itensTemp = new ArrayList<>();

        if (ids != null && ids.length > 0) {
            for (int i = 0; i < ids.length; i++) {
                ItensTransacao item = new ItensTransacao();
                item.setId_produto_ingrediente(Integer.parseInt(ids[i]));
                item.setTipo_item(tipos[i]);
                item.setQuantidade(Double.parseDouble(qtds[i]));
                item.setUnidade_medida(unids[i]);
                item.setPreco_unitario(Double.parseDouble(precos[i]));

                if (item.isTipoProduto()) {
                    item.setProduto(objProdutoDao.buscarProdutoPorId(item.getId_produto_ingrediente()));
                } else {
                    item.setIngrediente(objIngredienteDao.buscarIngredientePorId(item.getId_produto_ingrediente()));
                }
                itensTemp.add(item);
            }
        }

        if (itensTemp.isEmpty()) {
            rq.setAttribute("mensagem", "Adicione pelo menos um item à transação!");
            this.encaminharPagina(rq, rp);
            return;
        }

        TransacaoComercial objTransacao = new TransacaoComercial();
        objTransacao.setId_transacao(Integer.parseInt(id_transacao));
        objTransacao.setTipo_transacao(tipo_transacao);
        if ("venda".equals(tipo_transacao) && (id_parte_relacionada == null || id_parte_relacionada.trim().isEmpty())) {
            objTransacao.setId_parte_relacionada(null);
        } else {
            objTransacao.setId_parte_relacionada(Integer.parseInt(id_parte_relacionada));
        }
        objTransacao.setData_transacao(LocalDateTime.parse(data_transacao));
        objTransacao.setNumero_documento(numero_documento);
        objTransacao.setStatus_transacao(status_transacao);
        objTransacao.setForma_pagamento(forma_pagamento);
        objTransacao.setObservacao(observacao);

        double valorTotal = 0;
        for (ItensTransacao item : itensTemp) {
            valorTotal += item.getQuantidade() * item.getPreco_unitario();
            objTransacao.addItem(item);
        }
        objTransacao.setValor_total(valorTotal);

        objTransacaoDao.alterarTransacao(objTransacao);
        objItensTransacaoDao.excluirItensPorTransacao(objTransacao.getId_transacao());

        for (ItensTransacao item : itensTemp) {
            item.setId_transacao(objTransacao.getId_transacao());
            objItensTransacaoDao.salvarItemTransacao(item);
        }

        rq.getSession().removeAttribute("itensTemp");
        rq.setAttribute("mensagem", "Transação alterada com sucesso");
        this.encaminharPagina(rq, rp);
    }

    protected void excluir(HttpServletRequest rq, HttpServletResponse rp, String id_transacao)
        throws ServletException, IOException {
        TransacaoComercial transacao = objTransacaoDao.buscarTransacaoPorId(Integer.parseInt(id_transacao));
        rq.setAttribute("opcao", "executarExcluir");
        rq.setAttribute("id_transacao", id_transacao);
        rq.setAttribute("tipo_transacao", transacao.getTipo_transacao());
        rq.setAttribute("id_parte_relacionada", transacao.getId_parte_relacionada() != null ? transacao.getId_parte_relacionada().toString() : "");
        rq.setAttribute("data_transacao", transacao.getData_transacao() != null ? transacao.getData_transacao().toString().substring(0, 16) : "");
        rq.setAttribute("valor_total", transacao.getValor_total());
        rq.setAttribute("numero_documento", transacao.getNumero_documento());
        rq.setAttribute("status_transacao", transacao.getStatus_transacao());
        rq.setAttribute("forma_pagamento", transacao.getForma_pagamento());
        rq.setAttribute("observacao", transacao.getObservacao());
        rq.setAttribute("itensTemp", transacao.getItens());
        rq.setAttribute("mensagem", "Confirme a exclusão");
        this.encaminharPagina(rq, rp);
    }

    protected void executarExcluir(HttpServletRequest rq, HttpServletResponse rp, String id_transacao)
        throws ServletException, IOException {
        TransacaoComercial objTransacao = new TransacaoComercial();
        objTransacao.setId_transacao(Integer.parseInt(id_transacao));
        objItensTransacaoDao.excluirItensPorTransacao(objTransacao.getId_transacao());
        objTransacaoDao.excluirTransacao(objTransacao);
        rq.setAttribute("mensagem", "Transação excluída com sucesso");
        this.encaminharPagina(rq, rp);
    }

    protected void cancelar(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        rq.getSession().removeAttribute("itensTemp");
        rq.setAttribute("opcao", "cadastrar");
        rq.setAttribute("id_transacao", "");
        rq.setAttribute("tipo_transacao", "compra");
        rq.setAttribute("id_parte_relacionada", "");
        rq.setAttribute("data_transacao", "");
        rq.setAttribute("valor_total", "");
        rq.setAttribute("numero_documento", "");
        rq.setAttribute("status_transacao", "");
        rq.setAttribute("forma_pagamento", "");
        rq.setAttribute("observacao", "");
        rq.setAttribute("itensTemp", new ArrayList<>());
        rq.setAttribute("mensagem", "");
        this.encaminharPagina(rq, rp);
    }

    protected void encaminharPagina(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        List<TransacaoComercial> listaTransacoes = this.objTransacaoDao.buscarTodasTransacoes();
        List<Fornecedor> listaFornecedores = this.objFornecedorDao.buscarTodosFornecedores();
        List<Produto> listaProdutos = this.objProdutoDao.buscarTodosProdutos();
        List<Ingrediente> listaIngredientes = this.objIngredienteDao.buscarTodosIngredientes();
        List<Cliente> listaClientes = this.objClienteDao.buscarTodosClientes();

        rq.setAttribute("listaTransacoes", listaTransacoes);
        rq.setAttribute("listaFornecedores", listaFornecedores);
        rq.setAttribute("listaProdutos", listaProdutos);
        rq.setAttribute("listaIngredientes", listaIngredientes);
        rq.setAttribute("listaClientes", listaClientes);

        RequestDispatcher dispatcher = rq.getRequestDispatcher("/CadastroTransacaoComercial.jsp");
        dispatcher.forward(rq, rp);
    }
}
