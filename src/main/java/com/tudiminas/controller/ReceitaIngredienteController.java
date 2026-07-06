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

    String id_receita_ingrediente;
    String id_receita;
    String id_ingrediente;
    String id_semi_produto;
    String quantidade;
    String unidade_medida;

    private ReceitaIngrediente objReceitaIngrediente;
    private ReceitaIngredienteDao objReceitaIngredienteDao;
    private ReceitaDao objReceitaDao;
    private IngredienteDao objIngredienteDao;
    private SemiProdutoDao objSemiProdutoDao;

    @Override
    public void init() throws ServletException {
        this.objReceitaIngrediente = new ReceitaIngrediente();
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

            this.id_receita_ingrediente = rq.getParameter("id_receita_ingrediente");
            this.id_receita = rq.getParameter("id_receita");
            this.id_ingrediente = rq.getParameter("id_ingrediente");
            this.id_semi_produto = rq.getParameter("id_semi_produto");
            this.quantidade = rq.getParameter("quantidade");
            this.unidade_medida = rq.getParameter("unidade_medida");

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
        this.objReceitaIngrediente.setId_receita(Integer.parseInt(this.id_receita));
        if (this.id_ingrediente != null && !this.id_ingrediente.isEmpty() && !this.id_ingrediente.equals("0")) {
            this.objReceitaIngrediente.setId_ingrediente(Integer.parseInt(this.id_ingrediente));
        }
        if (this.id_semi_produto != null && !this.id_semi_produto.isEmpty() && !this.id_semi_produto.equals("0")) {
            this.objReceitaIngrediente.setId_semi_produto(Integer.parseInt(this.id_semi_produto));
        }
        this.objReceitaIngrediente.setQuantidade(Double.parseDouble(this.quantidade));
        this.objReceitaIngrediente.setUnidade_medida(this.unidade_medida);
        this.objReceitaIngredienteDao.salvarReceitaIngrediente(this.objReceitaIngrediente);
        request.setAttribute("mensagem", "Item da receita cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_receita_ingrediente", this.id_receita_ingrediente);
        request.setAttribute("id_receita", this.id_receita);
        request.setAttribute("id_ingrediente", this.id_ingrediente);
        request.setAttribute("id_semi_produto", this.id_semi_produto);
        request.setAttribute("quantidade", this.quantidade);
        request.setAttribute("unidade_medida", this.unidade_medida);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objReceitaIngrediente.setId_receita_ingrediente(Integer.parseInt(this.id_receita_ingrediente));
        this.objReceitaIngrediente.setId_receita(Integer.parseInt(this.id_receita));
        if (this.id_ingrediente != null && !this.id_ingrediente.isEmpty() && !this.id_ingrediente.equals("0")) {
            this.objReceitaIngrediente.setId_ingrediente(Integer.parseInt(this.id_ingrediente));
        }
        if (this.id_semi_produto != null && !this.id_semi_produto.isEmpty() && !this.id_semi_produto.equals("0")) {
            this.objReceitaIngrediente.setId_semi_produto(Integer.parseInt(this.id_semi_produto));
        }
        this.objReceitaIngrediente.setQuantidade(Double.parseDouble(this.quantidade));
        this.objReceitaIngrediente.setUnidade_medida(this.unidade_medida);
        this.objReceitaIngredienteDao.alterarReceitaIngrediente(this.objReceitaIngrediente);
        request.setAttribute("mensagem", "Item da receita alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_receita_ingrediente", this.id_receita_ingrediente);
        request.setAttribute("id_receita", this.id_receita);
        request.setAttribute("id_ingrediente", this.id_ingrediente);
        request.setAttribute("id_semi_produto", this.id_semi_produto);
        request.setAttribute("quantidade", this.quantidade);
        request.setAttribute("unidade_medida", this.unidade_medida);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objReceitaIngrediente.setId_receita_ingrediente(Integer.parseInt(this.id_receita_ingrediente));
        this.objReceitaIngredienteDao.excluirReceitaIngrediente(this.objReceitaIngrediente);
        request.setAttribute("mensagem", "Item da receita excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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