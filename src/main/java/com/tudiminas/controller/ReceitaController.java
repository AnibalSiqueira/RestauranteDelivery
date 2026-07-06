package com.tudiminas.controller;

import com.tudiminas.model.dao.ProdutoDao;
import com.tudiminas.model.dao.ReceitaDao;
import com.tudiminas.model.dao.SemiProdutoDao;
import com.tudiminas.model.entity.Produto;
import com.tudiminas.model.entity.Receita;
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

@WebServlet(WebConstant.BASE_PATH + "/ReceitaController")
public class ReceitaController extends HttpServlet {

    String id_receita;
    String id_produto;
    String id_semi_produto;
    String descricao_receita;
    String porcoes;

    private Receita objReceita;
    private ReceitaDao objReceitaDao;
    private ProdutoDao objProdutoDao;
    private SemiProdutoDao objSemiProdutoDao;

    @Override
    public void init() throws ServletException {
        this.objReceita = new Receita();
        this.objReceitaDao = new ReceitaDao();
        this.objProdutoDao = new ProdutoDao();
        this.objSemiProdutoDao = new SemiProdutoDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            this.id_receita = rq.getParameter("id_receita");
            this.id_produto = rq.getParameter("id_produto");
            this.id_semi_produto = rq.getParameter("id_semi_produto");
            this.descricao_receita = rq.getParameter("descricao_receita");
            this.porcoes = rq.getParameter("porcoes");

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
        if (id_produto != null && !id_produto.isEmpty() && !id_produto.equals("0")) {
            this.objReceita.setId_produto(Integer.parseInt(id_produto));
        }
        if (id_semi_produto != null && !id_semi_produto.isEmpty() && !id_semi_produto.equals("0")) {
            this.objReceita.setId_semi_produto(Integer.parseInt(id_semi_produto));
        }
        this.objReceita.setDescricao_receita(this.descricao_receita);
        this.objReceita.setPorcoes(Integer.parseInt(this.porcoes));
        this.objReceitaDao.salvarReceita(this.objReceita);
        request.setAttribute("mensagem", "Receita cadastrada com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_receita", this.id_receita);
        request.setAttribute("id_produto", this.id_produto);
        request.setAttribute("id_semi_produto", this.id_semi_produto);
        request.setAttribute("descricao_receita", this.descricao_receita);
        request.setAttribute("porcoes", this.porcoes);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objReceita.setId_receita(Integer.parseInt(this.id_receita));
        if (this.id_produto != null && !this.id_produto.isEmpty() && !this.id_produto.equals("0")) {
            this.objReceita.setId_produto(Integer.parseInt(this.id_produto));
        }
        if (this.id_semi_produto != null && !this.id_semi_produto.isEmpty() && !this.id_semi_produto.equals("0")) {
            this.objReceita.setId_semi_produto(Integer.parseInt(this.id_semi_produto));
        }
        this.objReceita.setDescricao_receita(this.descricao_receita);
        this.objReceita.setPorcoes(Integer.parseInt(this.porcoes));
        this.objReceitaDao.alterarReceita(this.objReceita);
        request.setAttribute("mensagem", "Cadastro da receita alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_receita", this.id_receita);
        request.setAttribute("id_produto", this.id_produto);
        request.setAttribute("id_semi_produto", this.id_semi_produto);
        request.setAttribute("descricao_receita", this.descricao_receita);
        request.setAttribute("porcoes", this.porcoes);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objReceita.setId_receita(Integer.parseInt(this.id_receita));
        this.objReceitaDao.excluirReceita(this.objReceita);
        request.setAttribute("mensagem", "Cadastro da receita excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id_receita", "");
        request.setAttribute("id_produto", "0");
        request.setAttribute("id_semi_produto", "0");
        request.setAttribute("descricao_receita", "");
        request.setAttribute("porcoes", "1");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Receita> listaReceitas = this.objReceitaDao.buscarTodasReceitas();
        List<Produto> listaProdutos = this.objProdutoDao.buscarTodos();
        List<SemiProduto> listaSemiProdutos = this.objSemiProdutoDao.buscarTodos();
        
        request.setAttribute("listaReceitas", listaReceitas);
        request.setAttribute("listaProdutos", listaProdutos);
        request.setAttribute("listaSemiProdutos", listaSemiProdutos);
        
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroReceita.jsp");
        dispatcher.forward(request, response);
    }

}