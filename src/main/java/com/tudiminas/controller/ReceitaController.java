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

    private ReceitaDao objReceitaDao;
    private ProdutoDao objProdutoDao;
    private SemiProdutoDao objSemiProdutoDao;

    @Override
    public void init() throws ServletException {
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

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_receita = rq.getParameter("id_receita");
            String id_produto = rq.getParameter("id_produto");
            String id_semi_produto = rq.getParameter("id_semi_produto");
            String descricao_receita = rq.getParameter("descricao_receita");
            String porcoes = rq.getParameter("porcoes");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp, id_produto, id_semi_produto, descricao_receita, porcoes);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp, id_receita, id_produto, id_semi_produto, descricao_receita, porcoes);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp, id_receita, id_produto, id_semi_produto, descricao_receita, porcoes);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp, id_receita, id_produto, id_semi_produto, descricao_receita, porcoes);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp, id_receita);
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
                             String id_produto, String id_semi_produto, String descricao_receita, String porcoes)
        throws ServletException, IOException {
        Receita objReceita = new Receita();
        if (id_produto != null && !id_produto.isEmpty() && !id_produto.equals("0")) {
            objReceita.setId_produto(Integer.parseInt(id_produto));
        }
        if (id_semi_produto != null && !id_semi_produto.isEmpty() && !id_semi_produto.equals("0")) {
            objReceita.setId_semi_produto(Integer.parseInt(id_semi_produto));
        }
        objReceita.setDescricao_receita(descricao_receita);
        objReceita.setPorcoes(Integer.parseInt(porcoes));
        this.objReceitaDao.salvarReceita(objReceita);
        request.setAttribute("mensagem", "Receita cadastrada com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_receita, String id_produto, String id_semi_produto,
                                    String descricao_receita, String porcoes)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_receita", id_receita);
        request.setAttribute("id_produto", id_produto);
        request.setAttribute("id_semi_produto", id_semi_produto);
        request.setAttribute("descricao_receita", descricao_receita);
        request.setAttribute("porcoes", porcoes);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_receita, String id_produto, String id_semi_produto,
                                   String descricao_receita, String porcoes)
        throws ServletException, IOException {
        Receita objReceita = new Receita();
        objReceita.setId_receita(Integer.parseInt(id_receita));
        if (id_produto != null && !id_produto.isEmpty() && !id_produto.equals("0")) {
            objReceita.setId_produto(Integer.parseInt(id_produto));
        }
        if (id_semi_produto != null && !id_semi_produto.isEmpty() && !id_semi_produto.equals("0")) {
            objReceita.setId_semi_produto(Integer.parseInt(id_semi_produto));
        }
        objReceita.setDescricao_receita(descricao_receita);
        objReceita.setPorcoes(Integer.parseInt(porcoes));
        this.objReceitaDao.alterarReceita(objReceita);
        request.setAttribute("mensagem", "Cadastro da receita alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_receita, String id_produto, String id_semi_produto,
                                    String descricao_receita, String porcoes)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_receita", id_receita);
        request.setAttribute("id_produto", id_produto);
        request.setAttribute("id_semi_produto", id_semi_produto);
        request.setAttribute("descricao_receita", descricao_receita);
        request.setAttribute("porcoes", porcoes);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_receita)
        throws ServletException, IOException {
        Receita objReceita = new Receita();
        objReceita.setId_receita(Integer.parseInt(id_receita));
        this.objReceitaDao.excluirReceita(objReceita);
        request.setAttribute("mensagem", "Cadastro da receita excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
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
