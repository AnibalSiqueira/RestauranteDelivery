package com.tudiminas.controller;

import com.tudiminas.model.dao.CompraDao;
import com.tudiminas.model.dao.MovimentacaoFinanceiraDao;
import com.tudiminas.model.dao.PedidoDao;
import com.tudiminas.model.entity.Compra;
import com.tudiminas.model.entity.MovimentacaoFinanceira;
import com.tudiminas.model.entity.Pedido;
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

    String id_movimentacao;
    String data_hora_movimentacao;
    String tipo_movimentacao;
    String valor;
    String descricao;
    String id_pedido;
    String id_compra;
    String forma_pagamento;

    private MovimentacaoFinanceira objMovimentacao;
    private MovimentacaoFinanceiraDao objMovimentacaoDao;
    private PedidoDao objPedidoDao;
    private CompraDao objCompraDao;

    @Override
    public void init() throws ServletException {
        this.objMovimentacao = new MovimentacaoFinanceira();
        this.objMovimentacaoDao = new MovimentacaoFinanceiraDao();
        this.objPedidoDao = new PedidoDao();
        this.objCompraDao = new CompraDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            this.id_movimentacao = rq.getParameter("id_movimentacao");
            this.data_hora_movimentacao = rq.getParameter("data_hora_movimentacao");
            this.tipo_movimentacao = rq.getParameter("tipo_movimentacao");
            this.valor = rq.getParameter("valor");
            this.descricao = rq.getParameter("descricao");
            this.id_pedido = rq.getParameter("id_pedido");
            this.id_compra = rq.getParameter("id_compra");
            this.forma_pagamento = rq.getParameter("forma_pagamento");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp);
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
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objMovimentacao.setData_hora_movimentacao(LocalDateTime.parse(this.data_hora_movimentacao));
        this.objMovimentacao.setTipo_movimentacao(this.tipo_movimentacao);
        this.objMovimentacao.setValor(Double.parseDouble(this.valor));
        this.objMovimentacao.setDescricao(this.descricao);
        
        if (this.id_pedido != null && !this.id_pedido.isEmpty() && !this.id_pedido.equals("0")) {
            Pedido pedido = this.objPedidoDao.buscarPedidoPorId(Integer.parseInt(this.id_pedido));
            this.objMovimentacao.setPedido(pedido);
        }
        
        if (this.id_compra != null && !this.id_compra.isEmpty() && !this.id_compra.equals("0")) {
            Compra compra = this.objCompraDao.buscarCompraPorId(Integer.parseInt(this.id_compra));
            this.objMovimentacao.setCompra(compra);
        }
        
        this.objMovimentacao.setForma_pagamento(this.forma_pagamento);
        this.objMovimentacaoDao.salvarMovimentacao(this.objMovimentacao);
        request.setAttribute("mensagem", "Movimentação financeira cadastrada com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_movimentacao", this.id_movimentacao);
        request.setAttribute("data_hora_movimentacao", this.data_hora_movimentacao);
        request.setAttribute("tipo_movimentacao", this.tipo_movimentacao);
        request.setAttribute("valor", this.valor);
        request.setAttribute("descricao", this.descricao);
        request.setAttribute("id_pedido", this.id_pedido);
        request.setAttribute("id_compra", this.id_compra);
        request.setAttribute("forma_pagamento", this.forma_pagamento);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objMovimentacao.setId_movimentacao(Integer.parseInt(this.id_movimentacao));
        this.objMovimentacao.setData_hora_movimentacao(LocalDateTime.parse(this.data_hora_movimentacao));
        this.objMovimentacao.setTipo_movimentacao(this.tipo_movimentacao);
        this.objMovimentacao.setValor(Double.parseDouble(this.valor));
        this.objMovimentacao.setDescricao(this.descricao);
        
        if (this.id_pedido != null && !this.id_pedido.isEmpty() && !this.id_pedido.equals("0")) {
            Pedido pedido = this.objPedidoDao.buscarPedidoPorId(Integer.parseInt(this.id_pedido));
            this.objMovimentacao.setPedido(pedido);
        }
        
        if (this.id_compra != null && !this.id_compra.isEmpty() && !this.id_compra.equals("0")) {
            Compra compra = this.objCompraDao.buscarCompraPorId(Integer.parseInt(this.id_compra));
            this.objMovimentacao.setCompra(compra);
        }
        
        this.objMovimentacao.setForma_pagamento(this.forma_pagamento);
        this.objMovimentacaoDao.alterarMovimentacao(this.objMovimentacao);
        request.setAttribute("mensagem", "Movimentação financeira alterada com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_movimentacao", this.id_movimentacao);
        request.setAttribute("data_hora_movimentacao", this.data_hora_movimentacao);
        request.setAttribute("tipo_movimentacao", this.tipo_movimentacao);
        request.setAttribute("valor", this.valor);
        request.setAttribute("descricao", this.descricao);
        request.setAttribute("id_pedido", this.id_pedido);
        request.setAttribute("id_compra", this.id_compra);
        request.setAttribute("forma_pagamento", this.forma_pagamento);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objMovimentacao.setId_movimentacao(Integer.parseInt(this.id_movimentacao));
        this.objMovimentacaoDao.excluirMovimentacao(this.objMovimentacao);
        request.setAttribute("mensagem", "Movimentação financeira excluída com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id_movimentacao", "");
        request.setAttribute("data_hora_movimentacao", "");
        request.setAttribute("tipo_movimentacao", "entrada");
        request.setAttribute("valor", "");
        request.setAttribute("descricao", "");
        request.setAttribute("id_pedido", "0");
        request.setAttribute("id_compra", "0");
        request.setAttribute("forma_pagamento", "dinheiro");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<MovimentacaoFinanceira> listaMovimentacoes = this.objMovimentacaoDao.buscarTodasMovimentacoes();
        List<Pedido> listaPedidos = this.objPedidoDao.buscarTodosPedidos();
        List<Compra> listaCompras = this.objCompraDao.buscarTodasCompras();
        
        request.setAttribute("listaMovimentacoes", listaMovimentacoes);
        request.setAttribute("listaPedidos", listaPedidos);
        request.setAttribute("listaCompras", listaCompras);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroMovimentacaoFinanceira.jsp");
        dispatcher.forward(request, response);
    }

}