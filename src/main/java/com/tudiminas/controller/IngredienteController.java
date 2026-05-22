package com.tudiminas.controller;

import com.tudiminas.model.dao.IngredienteDao;
import com.tudiminas.model.entity.Ingrediente;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/IngredienteController")
public class IngredienteController extends HttpServlet {

    String id_ingrediente;
    String nome_ingrediente;
    String unidade_medida;
    String estoque_atual;
    String estoque_minimo;
    String custo_unitario;
    Ingrediente objIngrediente;
    IngredienteDao objIngredienteDao;

    @Override
    public void init() throws ServletException {
        this.objIngrediente = new Ingrediente();
        this.objIngredienteDao = new IngredienteDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            this.id_ingrediente = rq.getParameter("id_ingrediente");
            this.nome_ingrediente = rq.getParameter("nome_ingrediente");
            this.unidade_medida = rq.getParameter("unidade_medida");
            this.estoque_atual = rq.getParameter("estoque_atual");
            this.estoque_minimo = rq.getParameter("estoque_minimo");
            this.custo_unitario = rq.getParameter("custo_unitario");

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
        this.objIngrediente.setNome_ingrediente(this.nome_ingrediente);
        this.objIngrediente.setUnidade_medida(this.unidade_medida);
        this.objIngrediente.setEstoque_atual(Double.valueOf(this.estoque_atual));
        this.objIngrediente.setEstoque_minimo(Double.valueOf(this.estoque_minimo));
        this.objIngrediente.setCusto_unitario(Double.valueOf(this.custo_unitario));
        this.objIngredienteDao.salvarIngrediente(this.objIngrediente);
        request.setAttribute("mensagem", "Ingrediente cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao","executarAlterar");
        request.setAttribute("id_ingrediente", this.id_ingrediente);
        request.setAttribute("nome_ingrediente", this.nome_ingrediente);
        request.setAttribute("unidade_medida", this.unidade_medida);
        request.setAttribute("estoque_atual", this.estoque_atual);
        request.setAttribute("estoque_minimo", this.estoque_minimo);
        request.setAttribute("custo_unitario", this.custo_unitario);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objIngrediente.setId_ingrediente(Integer.valueOf(this.id_ingrediente));
        this.objIngrediente.setNome_ingrediente(this.nome_ingrediente);
        this.objIngrediente.setUnidade_medida(this.unidade_medida);
        this.objIngrediente.setEstoque_atual(Double.valueOf(this.estoque_atual));
        this.objIngrediente.setEstoque_minimo(Double.valueOf(this.estoque_minimo));
        this.objIngrediente.setCusto_unitario(Double.valueOf(this.custo_unitario));
        this.objIngredienteDao.alterarIngrediente(this.objIngrediente);
        request.setAttribute("mensagem", "Cadastro do ingrediente alterado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao","executarExcluir");
        request.setAttribute("id_ingrediente", this.id_ingrediente);
        request.setAttribute("nome_ingrediente", this.nome_ingrediente);
        request.setAttribute("unidade_medida", this.unidade_medida);
        request.setAttribute("estoque_atual", this.estoque_atual);
        request.setAttribute("estoque_minimo", this.estoque_minimo);
        request.setAttribute("custo_unitario", this.custo_unitario);
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objIngrediente.setId_ingrediente(Integer.valueOf(this.id_ingrediente));
        this.objIngrediente.setNome_ingrediente(this.nome_ingrediente);
        this.objIngrediente.setUnidade_medida(this.unidade_medida);
        this.objIngrediente.setEstoque_atual(Double.valueOf(this.estoque_atual));
        this.objIngrediente.setEstoque_minimo(Double.valueOf(this.estoque_minimo));
        this.objIngrediente.setCusto_unitario(Double.valueOf(this.custo_unitario));
        this.objIngredienteDao.excluirIngrediente(this.objIngrediente);
        request.setAttribute("mensagem", "Cadastro do ingrediente excluido com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id_ingrediente", "0");
        request.setAttribute("nome_ingrediente", "");
        request.setAttribute("unidade_medida", "");
        request.setAttribute("estoque_atual", "");
        request.setAttribute("estoque_minimo", "");
        request.setAttribute("custo_unitario", "");

        this.encaminharPagina(request, response);

    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Ingrediente> listaIngrediente = this.objIngredienteDao.buscarTodosIngredientes();
        request.setAttribute("listaIngrediente",listaIngrediente);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroIngrediente.jsp");
        dispatcher.forward(request, response);
    }

}
