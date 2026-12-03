package com.tudiminas.controller;

import com.tudiminas.service.WebConstant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(WebConstant.BASE_PATH + "/PedidoController")
public class PedidoController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        String opcao = rq.getParameter("opcao");
        String id_pedido = rq.getParameter("id_pedido");
        
        String redirectUrl = WebConstant.BASE_PATH + "/TransacaoComercialController?opcao=novaTransacao&tipo=venda";
        if (id_pedido != null && !id_pedido.isEmpty()) {
            redirectUrl += "&id_transacao=" + id_pedido;
        }
        if (opcao != null && !opcao.isEmpty()) {
            redirectUrl += "&origemOpcao=" + opcao;
        }
        
        rp.sendRedirect(rq.getContextPath() + redirectUrl);
    }
}