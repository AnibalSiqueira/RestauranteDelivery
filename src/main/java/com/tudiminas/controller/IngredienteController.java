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

    private IngredienteDao objIngredienteDao;

    @Override
    public void init() throws ServletException {
        this.objIngredienteDao = new IngredienteDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_ingrediente = rq.getParameter("id_ingrediente");
            String nome_ingrediente = rq.getParameter("nome_ingrediente");
            String unidade_medida = rq.getParameter("unidade_medida");
            String estoque_atual = rq.getParameter("estoque_atual");
            String estoque_minimo = rq.getParameter("estoque_minimo");
            String custo_unitario = rq.getParameter("custo_unitario");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp, nome_ingrediente, unidade_medida, estoque_atual, estoque_minimo, custo_unitario);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp, id_ingrediente, nome_ingrediente, unidade_medida, estoque_atual, estoque_minimo, custo_unitario);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp, id_ingrediente, nome_ingrediente, unidade_medida, estoque_atual, estoque_minimo, custo_unitario);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp, id_ingrediente, nome_ingrediente, unidade_medida, estoque_atual, estoque_minimo, custo_unitario);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp, id_ingrediente);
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
                             String nome_ingrediente, String unidade_medida, String estoque_atual,
                             String estoque_minimo, String custo_unitario)
        throws ServletException, IOException {
        Ingrediente objIngrediente = new Ingrediente();
        objIngrediente.setNome_ingrediente(nome_ingrediente);
        objIngrediente.setUnidade_medida(unidade_medida);
        objIngrediente.setEstoque_atual(Double.valueOf(estoque_atual));
        objIngrediente.setEstoque_minimo(Double.valueOf(estoque_minimo));
        objIngrediente.setCusto_unitario(Double.valueOf(custo_unitario));
        this.objIngredienteDao.salvarIngrediente(objIngrediente);
        request.setAttribute("mensagem", "Ingrediente cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_ingrediente, String nome_ingrediente, String unidade_medida,
                                    String estoque_atual, String estoque_minimo, String custo_unitario)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_ingrediente", id_ingrediente);
        request.setAttribute("nome_ingrediente", nome_ingrediente);
        request.setAttribute("unidade_medida", unidade_medida);
        request.setAttribute("estoque_atual", estoque_atual);
        request.setAttribute("estoque_minimo", estoque_minimo);
        request.setAttribute("custo_unitario", custo_unitario);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_ingrediente, String nome_ingrediente, String unidade_medida,
                                   String estoque_atual, String estoque_minimo, String custo_unitario)
        throws ServletException, IOException {
        Ingrediente objIngrediente = new Ingrediente();
        objIngrediente.setId_ingrediente(Integer.valueOf(id_ingrediente));
        objIngrediente.setNome_ingrediente(nome_ingrediente);
        objIngrediente.setUnidade_medida(unidade_medida);
        objIngrediente.setEstoque_atual(Double.valueOf(estoque_atual));
        objIngrediente.setEstoque_minimo(Double.valueOf(estoque_minimo));
        objIngrediente.setCusto_unitario(Double.valueOf(custo_unitario));
        this.objIngredienteDao.alterarIngrediente(objIngrediente);
        request.setAttribute("mensagem", "Cadastro do ingrediente alterado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_ingrediente, String nome_ingrediente, String unidade_medida,
                                    String estoque_atual, String estoque_minimo, String custo_unitario)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_ingrediente", id_ingrediente);
        request.setAttribute("nome_ingrediente", nome_ingrediente);
        request.setAttribute("unidade_medida", unidade_medida);
        request.setAttribute("estoque_atual", estoque_atual);
        request.setAttribute("estoque_minimo", estoque_minimo);
        request.setAttribute("custo_unitario", custo_unitario);
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_ingrediente)
        throws ServletException, IOException {
        Ingrediente objIngrediente = new Ingrediente();
        objIngrediente.setId_ingrediente(Integer.valueOf(id_ingrediente));
        this.objIngredienteDao.excluirIngrediente(objIngrediente);
        request.setAttribute("mensagem", "Cadastro do ingrediente excluido com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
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
