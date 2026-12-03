package com.tudiminas.controller;

import com.tudiminas.model.dao.ProdutoDao;
import com.tudiminas.model.entity.Produto;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/ProdutoController")
public class ProdutoController extends HttpServlet {

    private ProdutoDao objProdutoDao;

    @Override
    public void init() throws ServletException {
        this.objProdutoDao = new ProdutoDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {

            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_produto = request.getParameter("id_produto");
            String nome_produto = request.getParameter("nome_produto");
            String descricao_produto = request.getParameter("descricao_produto");
            String categoria_produto = request.getParameter("categoria_produto");
            String preco_venda = request.getParameter("preco_venda");
            String custo_produto = request.getParameter("custo_produto");
            String disponivel = request.getParameter("disponivel");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(request, response, nome_produto, descricao_produto, categoria_produto,
                        preco_venda, custo_produto, disponivel);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(request, response, id_produto, nome_produto, descricao_produto,
                        categoria_produto, preco_venda, custo_produto, disponivel);
                    break;
                case "executarAlterar":
                    this.executarAlterar(request, response, id_produto, nome_produto, descricao_produto,
                        categoria_produto, preco_venda, custo_produto, disponivel);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(request, response, id_produto, nome_produto, descricao_produto,
                        categoria_produto, preco_venda, custo_produto, disponivel);
                    break;
                case "executarExcluir":
                    this.executarExcluir(request, response, id_produto);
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
                             String nome_produto, String descricao_produto, String categoria_produto,
                             String preco_venda, String custo_produto, String disponivel)
        throws ServletException, IOException {
        Produto objProduto = new Produto();
        objProduto.setNome_produto(nome_produto);
        objProduto.setDescricao_produto(descricao_produto);
        objProduto.setCategoria_produto(categoria_produto);
        objProduto.setPreco_venda(Double.parseDouble(preco_venda));
        objProduto.setCusto_produto(Double.parseDouble(custo_produto));
        objProduto.setDisponivel(Boolean.parseBoolean(disponivel));
        this.objProdutoDao.salvarProduto(objProduto);
        request.setAttribute("mensagem", "Cadastro do produto realizado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_produto, String nome_produto, String descricao_produto,
                                    String categoria_produto, String preco_venda, String custo_produto,
                                    String disponivel)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_produto", id_produto);
        request.setAttribute("nome_produto", nome_produto);
        request.setAttribute("descricao_produto", descricao_produto);
        request.setAttribute("categoria_produto", categoria_produto);
        request.setAttribute("preco_venda", preco_venda);
        request.setAttribute("custo_produto", custo_produto);
        request.setAttribute("disponivel", disponivel);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_produto, String nome_produto, String descricao_produto,
                                   String categoria_produto, String preco_venda, String custo_produto,
                                   String disponivel)
        throws ServletException, IOException {
        Produto objProduto = new Produto();
        objProduto.setId_produto(Integer.parseInt(id_produto));
        objProduto.setNome_produto(nome_produto);
        objProduto.setDescricao_produto(descricao_produto);
        objProduto.setCategoria_produto(categoria_produto);
        objProduto.setPreco_venda(Double.parseDouble(preco_venda));
        objProduto.setCusto_produto(Double.parseDouble(custo_produto));
        objProduto.setDisponivel(Boolean.parseBoolean(disponivel));
        this.objProdutoDao.alterarProduto(objProduto);
        request.setAttribute("mensagem", "Cadastro do produto alterado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_produto, String nome_produto, String descricao_produto,
                                    String categoria_produto, String preco_venda, String custo_produto,
                                    String disponivel)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_produto", id_produto);
        request.setAttribute("nome_produto", nome_produto);
        request.setAttribute("descricao_produto", descricao_produto);
        request.setAttribute("categoria_produto", categoria_produto);
        request.setAttribute("preco_venda", preco_venda);
        request.setAttribute("custo_produto", custo_produto);
        request.setAttribute("disponivel", disponivel);
        request.setAttribute("mensagem", "Clique no botão salvar para confirmar a exclusão");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_produto)
        throws ServletException, IOException {
        Produto objProduto = new Produto();
        objProduto.setId_produto(Integer.parseInt(id_produto));
        this.objProdutoDao.excluirProduto(objProduto);
        request.setAttribute("mensagem", "Cadastro do produto excluído com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("id_produto", "");
        request.setAttribute("nome_produto", "");
        request.setAttribute("descricao_produto", "");
        request.setAttribute("categoria_produto", "");
        request.setAttribute("preco_venda", "");
        request.setAttribute("custo_produto", "");
        request.setAttribute("disponivel", "1");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Produto> listaProduto = this.objProdutoDao.buscarTodosProdutos();
        request.setAttribute("listaProdutos", listaProduto);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroProduto.jsp");
        dispatcher.forward(request, response);
    }

}
