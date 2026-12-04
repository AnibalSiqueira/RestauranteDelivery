package com.tudiminas.controller;

import com.tudiminas.service.WebConstant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet(WebConstant.BASE_PATH + "/CompraController")
public class CompraController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        String opcao = rq.getParameter("opcao");
        String id_compra = rq.getParameter("id_compra");
        
        String redirectUrl = WebConstant.BASE_PATH + "/TransacaoComercialController?opcao=novaTransacao&tipo=compra";
        if (id_compra != null && !id_compra.isEmpty()) {
            redirectUrl += "&id_transacao=" + id_compra;
        }
        if (opcao != null && !opcao.isEmpty()) {
            redirectUrl += "&origemOpcao=" + opcao;
        }
        
        rp.sendRedirect(rq.getContextPath() + redirectUrl);
    }
}