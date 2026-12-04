package com.tudiminas.controller;

import com.tudiminas.model.dao.MovimentacaoFinanceiraDao;
import com.tudiminas.model.dao.TransacaoComercialDao;
import com.tudiminas.model.entity.MovimentacaoFinanceira;
import com.tudiminas.model.entity.TransacaoComercial;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/MovimentacaoFinanceiraController")
public class MovimentacaoFinanceiraController extends HttpServlet {

    private MovimentacaoFinanceiraDao objMovimentacaoDao;
    private TransacaoComercialDao objTransacaoDao;

    @Override
    public void init() throws ServletException {
        this.objMovimentacaoDao = new MovimentacaoFinanceiraDao();
        this.objTransacaoDao = new TransacaoComercialDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_movimentacao = rq.getParameter("id_movimentacao");
            String data_hora_movimentacao = rq.getParameter("data_hora_movimentacao");
            String tipo_movimentacao = rq.getParameter("tipo_movimentacao");
            String valor = rq.getParameter("valor");
            String descricao = rq.getParameter("descricao");
            String id_transacao = rq.getParameter("id_transacao");
            String forma_pagamento = rq.getParameter("forma_pagamento");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp, data_hora_movimentacao, tipo_movimentacao, valor, descricao,
                        id_transacao, forma_pagamento);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp, id_movimentacao, data_hora_movimentacao, tipo_movimentacao,
                        valor, descricao, id_transacao, forma_pagamento);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp, id_movimentacao, data_hora_movimentacao, tipo_movimentacao,
                        valor, descricao, id_transacao, forma_pagamento);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp, id_movimentacao, data_hora_movimentacao, tipo_movimentacao,
                        valor, descricao, id_transacao, forma_pagamento);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp, id_movimentacao);
                    break;
                case "cancelar":
                    this.cancelar(rq, rp);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }
        } catch (NumberFormatException NFE) {
            rp.getWriter().println("Erro: " + NFE.getMessage());
        } catch (IllegalArgumentException IAE) {
            rp.getWriter().println("Erro: " + IAE.getMessage());
        } catch (Exception e) {
            rp.getWriter().println("Erro inesperado: " + e.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response,
                             String data_hora_movimentacao, String tipo_movimentacao, String valor,
                             String descricao, String id_transacao, String forma_pagamento)
        throws ServletException, IOException {
        MovimentacaoFinanceira objMovimentacao = new MovimentacaoFinanceira();
        objMovimentacao.setData_hora_movimentacao(LocalDateTime.parse(data_hora_movimentacao));
        objMovimentacao.setTipo_movimentacao(tipo_movimentacao);
        objMovimentacao.setValor(Double.parseDouble(valor));
        objMovimentacao.setDescricao(descricao);

        if (id_transacao != null && !id_transacao.isEmpty() && !id_transacao.equals("0")) {
            TransacaoComercial transacao = this.objTransacaoDao.buscarTransacaoPorId(Integer.parseInt(id_transacao));
            objMovimentacao.setTransacao(transacao);
        }

        objMovimentacao.setForma_pagamento(forma_pagamento);
        this.objMovimentacaoDao.salvarMovimentacao(objMovimentacao);
        request.setAttribute("mensagem", "Movimentação financeira cadastrada com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_movimentacao, String data_hora_movimentacao, String tipo_movimentacao,
                                    String valor, String descricao, String id_transacao, String forma_pagamento)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_movimentacao", id_movimentacao);
        request.setAttribute("data_hora_movimentacao", data_hora_movimentacao);
        request.setAttribute("tipo_movimentacao", tipo_movimentacao);
        request.setAttribute("valor", valor);
        request.setAttribute("descricao", descricao);
        request.setAttribute("id_transacao", id_transacao);
        request.setAttribute("forma_pagamento", forma_pagamento);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_movimentacao, String data_hora_movimentacao, String tipo_movimentacao,
                                   String valor, String descricao, String id_transacao, String forma_pagamento)
        throws ServletException, IOException {
        MovimentacaoFinanceira objMovimentacao = new MovimentacaoFinanceira();
        objMovimentacao.setId_movimentacao(Integer.parseInt(id_movimentacao));
        objMovimentacao.setData_hora_movimentacao(LocalDateTime.parse(data_hora_movimentacao));
        objMovimentacao.setTipo_movimentacao(tipo_movimentacao);
        objMovimentacao.setValor(Double.parseDouble(valor));
        objMovimentacao.setDescricao(descricao);

        if (id_transacao != null && !id_transacao.isEmpty() && !id_transacao.equals("0")) {
            TransacaoComercial transacao = this.objTransacaoDao.buscarTransacaoPorId(Integer.parseInt(id_transacao));
            objMovimentacao.setTransacao(transacao);
        }

        objMovimentacao.setForma_pagamento(forma_pagamento);
        this.objMovimentacaoDao.alterarMovimentacao(objMovimentacao);
        request.setAttribute("mensagem", "Movimentação financeira alterada com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_movimentacao, String data_hora_movimentacao, String tipo_movimentacao,
                                    String valor, String descricao, String id_transacao, String forma_pagamento)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_movimentacao", id_movimentacao);
        request.setAttribute("data_hora_movimentacao", data_hora_movimentacao);
        request.setAttribute("tipo_movimentacao", tipo_movimentacao);
        request.setAttribute("valor", valor);
        request.setAttribute("descricao", descricao);
        request.setAttribute("id_transacao", id_transacao);
        request.setAttribute("forma_pagamento", forma_pagamento);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_movimentacao)
        throws ServletException, IOException {
        MovimentacaoFinanceira objMovimentacao = new MovimentacaoFinanceira();
        objMovimentacao.setId_movimentacao(Integer.parseInt(id_movimentacao));
        this.objMovimentacaoDao.excluirMovimentacao(objMovimentacao);
        request.setAttribute("mensagem", "Movimentação financeira excluída com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id_movimentacao", "");
        request.setAttribute("data_hora_movimentacao", "");
        request.setAttribute("tipo_movimentacao", "entrada");
        request.setAttribute("valor", "");
        request.setAttribute("descricao", "");
        request.setAttribute("id_transacao", "0");
        request.setAttribute("forma_pagamento", "dinheiro");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<MovimentacaoFinanceira> listaMovimentacoes = this.objMovimentacaoDao.buscarTodasMovimentacoes();
        List<TransacaoComercial> listaTransacoes = this.objTransacaoDao.buscarTodasTransacoes();

        request.setAttribute("listaMovimentacoes", listaMovimentacoes);
        request.setAttribute("listaTransacoes", listaTransacoes);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroMovimentacaoFinanceira.jsp");
        dispatcher.forward(request, response);
    }
}
