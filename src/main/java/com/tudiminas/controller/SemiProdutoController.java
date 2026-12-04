package com.tudiminas.controller;

import com.tudiminas.model.dao.SemiProdutoDao;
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

@WebServlet(WebConstant.BASE_PATH + "/SemiProdutoController")
public class SemiProdutoController extends HttpServlet {

    private SemiProdutoDao objSemiProdutoDao;

    @Override
    public void init() throws ServletException {
        this.objSemiProdutoDao = new SemiProdutoDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if(opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_semi_produto = rq.getParameter("id_semi_produto");
            String nome_semi_produto = rq.getParameter("nome_semi_produto");
            String descricao_semi_produto = rq.getParameter("descricao_semi_produto");
            String unidade_medida = rq.getParameter("unidade_medida");
            String estoque_atual = rq.getParameter("estoque_atual");
            String custo_producao = rq.getParameter("custo_producao");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp, nome_semi_produto, descricao_semi_produto, unidade_medida, estoque_atual, custo_producao);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp, id_semi_produto, nome_semi_produto, descricao_semi_produto, unidade_medida, estoque_atual, custo_producao);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp, id_semi_produto, nome_semi_produto, descricao_semi_produto, unidade_medida, estoque_atual, custo_producao);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp, id_semi_produto, nome_semi_produto, descricao_semi_produto, unidade_medida, estoque_atual, custo_producao);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp, id_semi_produto);
                    break;
                case "cancelar":
                    this.cancelar(rq, rp);
                    break;
                default:
                    throw new IllegalArgumentException("Opção Inválida: " + opcao);
            }

        } catch (NumberFormatException NFE) {
            rp.getWriter().println("Erro:" + NFE.getMessage());
        } catch (IllegalArgumentException IAE) {
            rp.getWriter().println("Erro:" + IAE.getMessage());
        } catch (Exception e) {
            rp.getWriter().println("Erro inesperado: " + e.getMessage());
        }
    }

    protected  void cadastrar(HttpServletRequest request, HttpServletResponse response,
                              String nome_semi_produto, String descricao_semi_produto, String unidade_medida,
                              String estoque_atual, String custo_producao)
        throws ServletException, IOException {
        SemiProduto objSemiProduto = new SemiProduto();
        objSemiProduto.setNome_semi_produto(nome_semi_produto);
        objSemiProduto.setDescricao_semi_produto(descricao_semi_produto);
        objSemiProduto.setUnidade_medida(unidade_medida);
        objSemiProduto.setEstoque_atual(Double.parseDouble(estoque_atual));
        objSemiProduto.setCusto_producao(Double.parseDouble(custo_producao));
        this.objSemiProdutoDao.salvarSemiProduto(objSemiProduto);
        request.setAttribute("mensagem", "Semi produto cadastrado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_semi_produto, String nome_semi_produto, String descricao_semi_produto,
                                    String unidade_medida, String estoque_atual, String custo_producao)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_semi_produto", id_semi_produto);
        request.setAttribute("nome_semi_produto", nome_semi_produto);
        request.setAttribute("descricao_semi_produto", descricao_semi_produto);
        request.setAttribute("unidade_medida", unidade_medida);
        request.setAttribute("estoque_atual", estoque_atual);
        request.setAttribute("custo_producao", custo_producao);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_semi_produto, String nome_semi_produto, String descricao_semi_produto,
                                   String unidade_medida, String estoque_atual, String custo_producao)
        throws ServletException, IOException {
        SemiProduto objSemiProduto = new SemiProduto();
        objSemiProduto.setId_semi_produto(Integer.parseInt(id_semi_produto));
        objSemiProduto.setNome_semi_produto(nome_semi_produto);
        objSemiProduto.setDescricao_semi_produto(descricao_semi_produto);
        objSemiProduto.setUnidade_medida(unidade_medida);
        objSemiProduto.setEstoque_atual(Double.parseDouble(estoque_atual));
        objSemiProduto.setCusto_producao(Double.parseDouble(custo_producao));
        this.objSemiProdutoDao.alterarSemiProduto(objSemiProduto);
        request.setAttribute("mensagem", "Cadastro do semi produto alterado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_semi_produto, String nome_semi_produto, String descricao_semi_produto,
                                    String unidade_medida, String estoque_atual, String custo_producao)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_semi_produto", id_semi_produto);
        request.setAttribute("nome_semi_produto", nome_semi_produto);
        request.setAttribute("descricao_semi_produto", descricao_semi_produto);
        request.setAttribute("unidade_medida", unidade_medida);
        request.setAttribute("estoque_atual", estoque_atual);
        request.setAttribute("custo_producao", custo_producao);
        request.setAttribute("mensagem", "Clique no botão salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_semi_produto)
        throws ServletException, IOException {
        SemiProduto objSemiProduto = new SemiProduto();
        objSemiProduto.setId_semi_produto(Integer.parseInt(id_semi_produto));
        this.objSemiProdutoDao.excluirSemiProduto(objSemiProduto);
        request.setAttribute("mensagem", "Cadastro do semi produto excluído com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("nome_semi_produto", "");
        request.setAttribute("descricao_semi_produto", "");
        request.setAttribute("unidade_medida", "");
        request.setAttribute("estoque_atual", "");
        request.setAttribute("custo_producao", "");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<SemiProduto> listaSemiProduto = this.objSemiProdutoDao.buscarTodosSemiProdutos();
        request.setAttribute("listaSemiProduto", listaSemiProduto);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroSemiProduto.jsp");
        dispatcher.forward(request, response);
    }

}
