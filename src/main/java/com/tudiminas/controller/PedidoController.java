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
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/PedidoController")
public class PedidoController extends HttpServlet {

    private PedidoDao objPedidoDao;

    @Override
    public void init() throws ServletException {
        this.objPedidoDao = new PedidoDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        try {
            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            String id_pedido = request.getParameter("id_pedido");
            String data_hora_pedido = request.getParameter("data_hora_pedido");
            String nome_cliente = request.getParameter("nome_cliente");
            String telefone_cliente = request.getParameter("telefone_cliente");
            String endereco_entrega = request.getParameter("endereco_entrega");
            String status_pedido = request.getParameter("status_pedido");
            String valor_total = request.getParameter("valor_total");
            String forma_pagamento = request.getParameter("forma_pagamento");
            String observacao = request.getParameter("observacao");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(request, response, data_hora_pedido, nome_cliente,
                        telefone_cliente, endereco_entrega, status_pedido, valor_total,
                        forma_pagamento, observacao);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(request, response, id_pedido, data_hora_pedido,
                        nome_cliente, telefone_cliente, endereco_entrega, status_pedido,
                        valor_total, forma_pagamento, observacao);
                    break;
                case "executarAlterar":
                    this.executarAlterar(request, response, id_pedido, data_hora_pedido,
                        nome_cliente, telefone_cliente, endereco_entrega, status_pedido,
                        valor_total, forma_pagamento, observacao);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(request, response, id_pedido, data_hora_pedido,
                        nome_cliente, telefone_cliente, endereco_entrega, status_pedido,
                        valor_total, forma_pagamento, observacao);
                    break;
                case "executarExcluir":
                    this.executarExcluir(request, response, id_pedido);
                    break;
                case "cancelar":
                    this.cancelar(request, response);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }
        } catch (NumberFormatException NFE) {
            response.getWriter().println("Erro: " + NFE.getMessage());
        } catch (IllegalArgumentException IAE) {
            response.getWriter().println("Erro: " + IAE.getMessage());
        } catch (Exception e) {
            response.getWriter().println("Erro inesperado: " + e.getMessage());
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response,
                             String data_hora_pedido, String nome_cliente,
                             String telefone_cliente, String endereco_entrega,
                             String status_pedido, String valor_total,
                             String forma_pagamento, String observacao)
        throws ServletException, IOException {

        Pedido objPedido = new Pedido();
        objPedido.setData_hora_pedido(LocalDateTime.now());
        objPedido.setNome_cliente(nome_cliente);
        objPedido.setTelefone_cliente(telefone_cliente);
        objPedido.setEndereco_entrega(endereco_entrega);
        objPedido.setStatus_pedido(status_pedido);
        objPedido.setValor_total(Double.valueOf(valor_total));
        objPedido.setForma_pagamento(forma_pagamento);
        objPedido.setObservacao(observacao);

        this.objPedidoDao.salvarPedido(objPedido);
        request.setAttribute("mensagem", "Pedido cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_pedido, String data_hora_pedido,
                                    String nome_cliente, String telefone_cliente,
                                    String endereco_entrega, String status_pedido,
                                    String valor_total, String forma_pagamento,
                                    String observacao)
        throws ServletException, IOException {

        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_pedido", id_pedido);
        request.setAttribute("data_hora_pedido", data_hora_pedido);
        request.setAttribute("nome_cliente", nome_cliente);
        request.setAttribute("telefone_cliente", telefone_cliente);
        request.setAttribute("endereco_entrega", endereco_entrega);
        request.setAttribute("status_pedido", status_pedido);
        request.setAttribute("valor_total", valor_total);
        request.setAttribute("forma_pagamento", forma_pagamento);
        request.setAttribute("observacao", observacao);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_pedido, String data_hora_pedido,
                                   String nome_cliente, String telefone_cliente,
                                   String endereco_entrega, String status_pedido,
                                   String valor_total, String forma_pagamento,
                                   String observacao)
        throws ServletException, IOException {

        Pedido objPedido = new Pedido();
        objPedido.setId_pedido(Integer.valueOf(id_pedido));
        objPedido.setData_hora_pedido(LocalDateTime.parse(data_hora_pedido));
        objPedido.setNome_cliente(nome_cliente);
        objPedido.setTelefone_cliente(telefone_cliente);
        objPedido.setEndereco_entrega(endereco_entrega);
        objPedido.setStatus_pedido(status_pedido);
        objPedido.setValor_total(Double.valueOf(valor_total));
        objPedido.setForma_pagamento(forma_pagamento);
        objPedido.setObservacao(observacao);

        this.objPedidoDao.alterarPedido(objPedido);
        request.setAttribute("mensagem", "Pedido alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_pedido, String data_hora_pedido,
                                    String nome_cliente, String telefone_cliente,
                                    String endereco_entrega, String status_pedido,
                                    String valor_total, String forma_pagamento,
                                    String observacao)
        throws ServletException, IOException {

        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_pedido", id_pedido);
        request.setAttribute("data_hora_pedido", data_hora_pedido);
        request.setAttribute("nome_cliente", nome_cliente);
        request.setAttribute("telefone_cliente", telefone_cliente);
        request.setAttribute("endereco_entrega", endereco_entrega);
        request.setAttribute("status_pedido", status_pedido);
        request.setAttribute("valor_total", valor_total);
        request.setAttribute("forma_pagamento", forma_pagamento);
        request.setAttribute("observacao", observacao);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_pedido)
        throws ServletException, IOException {

        Pedido objPedido = new Pedido();
        objPedido.setId_pedido(Integer.parseInt(id_pedido));
        this.objPedidoDao.excluirPedido(objPedido);
        request.setAttribute("mensagem", "Pedido excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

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

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {

        List<Pedido> listaPedidos = this.objPedidoDao.buscarTodosPedidos();
        request.setAttribute("listaPedidos", listaPedidos);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroPedido.jsp");
        dispatcher.forward(request, response);
    }

}
