package com.tudiminas.controller;

import com.tudiminas.model.dao.PedidoDao;
import com.tudiminas.model.entity.Pedido;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;
import java.time.LocalDateTime;

@WebServlet(WebConstant.BASE_PATH + "/PedidoController")
public class PedidoController extends HttpServlet {

    String id_pedido;
    String data_hora_pedido;
    String nome_cliente;
    String telefone_cliente;
    String endereco_entrega;
    String status_pedido;
    String valor_total;
    String forma_pagamento;
    String observacao;
    Pedido objPedido;
    PedidoDao objPedidoDao;

    @Override
    public void init() throws ServletException {
        this.objPedido = new Pedido();
        this.objPedidoDao = new PedidoDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            this.id_pedido = rq.getParameter("id_pedido");
            this.data_hora_pedido = rq.getParameter("data_hora_pedido");
            this.nome_cliente = rq.getParameter("nome_cliente");
            this.telefone_cliente = rq.getParameter("telefone_cliente");
            this.endereco_entrega = rq.getParameter("endereco_entrega");
            this.status_pedido = rq.getParameter("status_pedido");
            this.valor_total = rq.getParameter("valor_total");
            this.forma_pagamento = rq.getParameter("forma_pagamento");
            this.observacao = rq.getParameter("observacao");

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
        this.objPedido.setData_hora_pedido(LocalDateTime.now());
        this.objPedido.setNome_cliente(this.nome_cliente);
        this.objPedido.setTelefone_cliente(this.telefone_cliente);
        this.objPedido.setEndereco_entrega(this.endereco_entrega);
        this.objPedido.setStatus_pedido(this.status_pedido);
        this.objPedido.setValor_total(Double.parseDouble(this.valor_total));
        this.objPedido.setForma_pagamento(this.forma_pagamento);
        this.objPedido.setObservacao(this.observacao);
        this.objPedidoDao.salvarPedido(this.objPedido);
        request.setAttribute("mensagem", "Pedido cadastrado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_pedido", this.id_pedido);
        request.setAttribute("data_hora_pedido", this.data_hora_pedido);
        request.setAttribute("nome_cliente", this.nome_cliente);
        request.setAttribute("telefone_cliente", this.telefone_cliente);
        request.setAttribute("endereco_entrega", this.endereco_entrega);
        request.setAttribute("status_pedido", this.status_pedido);
        request.setAttribute("valor_total", this.valor_total);
        request.setAttribute("forma_pagamento", this.forma_pagamento);
        request.setAttribute("observacao", this.observacao);
        request.setAttribute("mensagem", "Edite os dados do pedido e clique no botão salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objPedido.setId_pedido(Integer.parseInt(this.id_pedido));
        this.objPedido.setData_hora_pedido(LocalDateTime.now());
        this.objPedido.setNome_cliente(this.nome_cliente);
        this.objPedido.setTelefone_cliente(this.telefone_cliente);
        this.objPedido.setEndereco_entrega(this.endereco_entrega);
        this.objPedido.setStatus_pedido(this.status_pedido);
        this.objPedido.setValor_total(Double.parseDouble(this.valor_total));
        this.objPedido.setForma_pagamento(this.forma_pagamento);
        this.objPedido.setObservacao(this.observacao);
        this.objPedidoDao.alterarPedido(this.objPedido);
        request.setAttribute("mensagem", "Pedido alterado com sucesso");
        this.encaminharPagina(request,response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_pedido", this.id_pedido);
        request.setAttribute("data_hora_pedido", this.data_hora_pedido);
        request.setAttribute("nome_cliente", this.nome_cliente);
        request.setAttribute("telefone_cliente", this.telefone_cliente);
        request.setAttribute("endereco_entrega", this.endereco_entrega);
        request.setAttribute("status_pedido", this.status_pedido);
        request.setAttribute("valor_total", this.valor_total);
        request.setAttribute("forma_pagamento", this.forma_pagamento);
        request.setAttribute("observacao", this.observacao);
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objPedido.setId_pedido(Integer.parseInt(this.id_pedido));
        this.objPedido.setData_hora_pedido(LocalDateTime.now());
        this.objPedido.setNome_cliente(this.nome_cliente);
        this.objPedido.setTelefone_cliente(this.telefone_cliente);
        this.objPedido.setEndereco_entrega(this.endereco_entrega);
        this.objPedido.setStatus_pedido(this.status_pedido);
        this.objPedido.setValor_total(Double.parseDouble(this.valor_total));
        this.objPedido.setForma_pagamento(this.forma_pagamento);
        this.objPedido.setObservacao(this.observacao);
        this.objPedidoDao.excluirPedido(this.objPedido);
        request.setAttribute("mensagem", "Pedido excluido com sucesso");
        this.encaminharPagina(request,response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id_pedido", "");
        request.setAttribute("data_hora_pedido", "");
        request.setAttribute("nome_cliente", "");
        request.setAttribute("telefone_cliente", "");
        request.setAttribute("endereco_entrega", "");
        request.setAttribute("status_pedido", "");
        request.setAttribute("valor_total", "");
        request.setAttribute("forma_pagamento", "");
        request.setAttribute("observacao", "");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Pedido> listaPedidos = this.objPedidoDao.buscarTodosPedidos();
        request.setAttribute("listaPedidos", listaPedidos);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroPedido.jsp");
        dispatcher.forward(request, response);
    }
}
