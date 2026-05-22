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

    String id_produto;
    String nome_produto;
    String descricao_produto;
    String categoria_produto;
    String preco_venda;
    String custo_produto;
    String disponivel;
    Produto objProduto;
    ProdutoDao objProdutoDao;

    @Override
    public void init() throws ServletException {
        this.objProduto = new Produto();
        this.objProdutoDao = new ProdutoDao();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        try {

            String opcao = request.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            this.id_produto = request.getParameter("id_produto");
            this.nome_produto = request.getParameter("nome_produto");
            this.descricao_produto = request.getParameter("descricao_produto");
            this.categoria_produto = request.getParameter("categoria_produto");
            this.preco_venda = request.getParameter("preco_venda");
            this.custo_produto = request.getParameter("custo_produto");
            this.disponivel = request.getParameter("disponivel");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(request, response);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(request, response);
                    break;
                case "executarAlterar":
                    this.executarAlterar(request, response);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(request, response);
                    break;
                case "executarExcluir":
                    this.executarExcluir(request, response);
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
        }
    }

    protected void cadastrar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objProduto.setNome_produto(this.nome_produto);
        this.objProduto.setDescricao_produto(this.descricao_produto);
        this.objProduto.setCategoria_produto(this.categoria_produto);
        this.objProduto.setPreco_venda(Double.parseDouble(this.preco_venda));
        this.objProduto.setCusto_produto(Double.parseDouble(this.custo_produto));
        this.objProduto.setDisponivel(Boolean.parseBoolean(this.disponivel));
        this.objProdutoDao.salvarProduto(this.objProduto);
        request.setAttribute("mensagem", "Cadastro do produto realizado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_produto", this.id_produto);
        request.setAttribute("nome_produto", this.nome_produto);
        request.setAttribute("descricao_produto", this.descricao_produto);
        request.setAttribute("categoria_produto", this.categoria_produto);
        request.setAttribute("preco_venda", this.preco_venda);
        request.setAttribute("custo_produto", this.custo_produto);
        request.setAttribute("disponivel", this.disponivel);
        request.setAttribute("mensagem", "Edite os dados e clique no botão salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objProduto.setId_produto(Integer.parseInt(this.id_produto));
        this.objProduto.setNome_produto(this.nome_produto);
        this.objProduto.setDescricao_produto(this.descricao_produto);
        this.objProduto.setCategoria_produto(this.categoria_produto);
        this.objProduto.setPreco_venda(Double.parseDouble(this.preco_venda));
        this.objProduto.setCusto_produto(Double.parseDouble(this.custo_produto));
        this.objProduto.setDisponivel(Boolean.parseBoolean(this.disponivel));
        this.objProdutoDao.alterarProduto(this.objProduto);
        request.setAttribute("mensagem", "Cadastro do produto alterado com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_produto", this.id_produto);
        request.setAttribute("nome_produto", this.nome_produto);
        request.setAttribute("descricao_produto", this.descricao_produto);
        request.setAttribute("categoria_produto", this.categoria_produto);
        request.setAttribute("preco_venda", this.preco_venda);
        request.setAttribute("custo_produto", this.custo_produto);
        request.setAttribute("disponivel", this.disponivel);
        request.setAttribute("mensagem", "Clique no botão salvar para confirmar a exclusão");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objProduto.setId_produto(Integer.parseInt(this.id_produto));
        this.objProduto.setNome_produto(this.nome_produto);
        this.objProduto.setDescricao_produto(this.descricao_produto);
        this.objProduto.setCategoria_produto(this.categoria_produto);
        this.objProduto.setPreco_venda(Double.parseDouble(this.preco_venda));
        this.objProduto.setCusto_produto(Double.parseDouble(this.custo_produto));
        this.objProduto.setDisponivel(Boolean.parseBoolean(this.disponivel));
        this.objProdutoDao.excluirProduto(this.objProduto);
        request.setAttribute("mensagem", "Cadastro do produto excluído com sucesso");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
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
