package com.tudiminas.controller;

import com.tudiminas.model.dao.IngredienteDao;
import com.tudiminas.model.dao.ReceitaDao;
import com.tudiminas.model.dao.ReceitaIngredienteDao;
import com.tudiminas.model.dao.SemiProdutoDao;
import com.tudiminas.model.entity.Ingrediente;
import com.tudiminas.model.entity.Receita;
import com.tudiminas.model.entity.ReceitaIngrediente;
import com.tudiminas.model.entity.SemiProduto;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/ReceitaIngredienteController")
public class ReceitaIngredienteController extends HttpServlet {

    private ReceitaIngredienteDao objReceitaIngredienteDao;
    private ReceitaDao objReceitaDao;
    private IngredienteDao objIngredienteDao;
    private SemiProdutoDao objSemiProdutoDao;

    @Override
    public void init() throws ServletException {
        this.objReceitaIngredienteDao = new ReceitaIngredienteDao();
        this.objReceitaDao = new ReceitaDao();
        this.objIngredienteDao = new IngredienteDao();
        this.objSemiProdutoDao = new SemiProdutoDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_receita_ingrediente = rq.getParameter("id_receita_ingrediente");
            String id_receita = rq.getParameter("id_receita");
            String id_ingrediente = rq.getParameter("id_ingrediente");
            String id_semi_produto = rq.getParameter("id_semi_produto");
            String quantidade = rq.getParameter("quantidade");
            String unidade_medida = rq.getParameter("unidade_medida");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp, id_receita, id_ingrediente, id_semi_produto, quantidade, unidade_medida);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp, id_receita_ingrediente, id_receita, id_ingrediente,
                        id_semi_produto, quantidade, unidade_medida);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp, id_receita_ingrediente, id_receita, id_ingrediente,
                        id_semi_produto, quantidade, unidade_medida);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp, id_receita_ingrediente, id_receita, id_ingrediente,
                        id_semi_produto, quantidade, unidade_medida);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp, id_receita_ingrediente);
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
                             String id_receita, String id_ingrediente, String id_semi_produto,
                             String quantidade, String unidade_medida)
        throws ServletException, IOException {
        ReceitaIngrediente objReceitaIngrediente = new ReceitaIngrediente();
        objReceitaIngrediente.setId_receita(Integer.parseInt(id_receita));
        if (id_ingrediente != null && !id_ingrediente.isEmpty() && !id_ingrediente.equals("0")) {
            objReceitaIngrediente.setId_ingrediente(Integer.parseInt(id_ingrediente));
        }
        if (id_semi_produto != null && !id_semi_produto.isEmpty() && !id_semi_produto.equals("0")) {
            objReceitaIngrediente.setId_semi_produto(Integer.parseInt(id_semi_produto));
        }
        objReceitaIngrediente.setQuantidade(Double.parseDouble(quantidade));
        objReceitaIngrediente.setUnidade_medida(unidade_medida);
        this.objReceitaIngredienteDao.salvarReceitaIngrediente(objReceitaIngrediente);
        request.setAttribute("mensagem", "Item da receita cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_receita_ingrediente, String id_receita, String id_ingrediente,
                                    String id_semi_produto, String quantidade, String unidade_medida)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_receita_ingrediente", id_receita_ingrediente);
        request.setAttribute("id_receita", id_receita);
        request.setAttribute("id_ingrediente", id_ingrediente);
        request.setAttribute("id_semi_produto", id_semi_produto);
        request.setAttribute("quantidade", quantidade);
        request.setAttribute("unidade_medida", unidade_medida);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_receita_ingrediente, String id_receita, String id_ingrediente,
                                   String id_semi_produto, String quantidade, String unidade_medida)
        throws ServletException, IOException {
        ReceitaIngrediente objReceitaIngrediente = new ReceitaIngrediente();
        objReceitaIngrediente.setId_receita_ingrediente(Integer.parseInt(id_receita_ingrediente));
        objReceitaIngrediente.setId_receita(Integer.parseInt(id_receita));
        if (id_ingrediente != null && !id_ingrediente.isEmpty() && !id_ingrediente.equals("0")) {
            objReceitaIngrediente.setId_ingrediente(Integer.parseInt(id_ingrediente));
        }
        if (id_semi_produto != null && !id_semi_produto.isEmpty() && !id_semi_produto.equals("0")) {
            objReceitaIngrediente.setId_semi_produto(Integer.parseInt(id_semi_produto));
        }
        objReceitaIngrediente.setQuantidade(Double.parseDouble(quantidade));
        objReceitaIngrediente.setUnidade_medida(unidade_medida);
        this.objReceitaIngredienteDao.alterarReceitaIngrediente(objReceitaIngrediente);
        request.setAttribute("mensagem", "Item da receita alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_receita_ingrediente, String id_receita, String id_ingrediente,
                                    String id_semi_produto, String quantidade, String unidade_medida)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_receita_ingrediente", id_receita_ingrediente);
        request.setAttribute("id_receita", id_receita);
        request.setAttribute("id_ingrediente", id_ingrediente);
        request.setAttribute("id_semi_produto", id_semi_produto);
        request.setAttribute("quantidade", quantidade);
        request.setAttribute("unidade_medida", unidade_medida);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_receita_ingrediente)
        throws ServletException, IOException {
        ReceitaIngrediente objReceitaIngrediente = new ReceitaIngrediente();
        objReceitaIngrediente.setId_receita_ingrediente(Integer.parseInt(id_receita_ingrediente));
        this.objReceitaIngredienteDao.excluirReceitaIngrediente(objReceitaIngrediente);
        request.setAttribute("mensagem", "Item da receita excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id_receita_ingrediente", "");
        request.setAttribute("id_receita", "0");
        request.setAttribute("id_ingrediente", "0");
        request.setAttribute("id_semi_produto", "0");
        request.setAttribute("quantidade", "");
        request.setAttribute("unidade_medida", "");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<ReceitaIngrediente> listaReceitaIngredientes = this.objReceitaIngredienteDao.buscarTodosReceitaIngredientes();
        List<Receita> listaReceitas = this.objReceitaDao.buscarTodasReceitas();
        List<Ingrediente> listaIngredientes = this.objIngredienteDao.buscarTodosIngredientes();
        List<SemiProduto> listaSemiProdutos = this.objSemiProdutoDao.buscarTodos();

        request.setAttribute("listaReceitaIngredientes", listaReceitaIngredientes);
        request.setAttribute("listaReceitas", listaReceitas);
        request.setAttribute("listaIngredientes", listaIngredientes);
        request.setAttribute("listaSemiProdutos", listaSemiProdutos);

        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroReceitaIngrediente.jsp");
        dispatcher.forward(request, response);
    }

}
