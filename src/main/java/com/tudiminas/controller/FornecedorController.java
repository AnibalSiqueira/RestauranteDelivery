package com.tudiminas.controller;

import com.tudiminas.model.dao.FornecedorDao;
import com.tudiminas.model.entity.Fornecedor;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/FornecedorController")
public class FornecedorController extends HttpServlet {

    String id_fornecedor;
    String cnpj_fornecedor;
    String razao_social_fornecedor;
    String nome_fantasia_fornecedor;
    String endereco_fornecedor;
    String telefone_fornecedor;
    String email_fornecedor;
    String ativo;
    FornecedorDao objFornecedorDao;
    Fornecedor objFornecedor;

    @Override
    public void init() throws ServletException{
        this.objFornecedor = new Fornecedor();
        this.objFornecedorDao = new FornecedorDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException,IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            this.id_fornecedor = rq.getParameter("id_fornecedor");
            this.cnpj_fornecedor = rq.getParameter("cnpj_fornecedor");
            this.razao_social_fornecedor = rq.getParameter("razao_social_fornecedor");
            this.nome_fantasia_fornecedor = rq.getParameter("nome_fantasia_fornecedor");
            this.endereco_fornecedor = rq.getParameter("endereco_fornecedor");
            this.telefone_fornecedor = rq.getParameter("telefone_fornecedor");
            this.email_fornecedor = rq.getParameter("email_fornecedor");
            this.ativo = rq.getParameter("ativo");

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
        this.objFornecedor.setCnpj_fornecedor(this.cnpj_fornecedor);
        this.objFornecedor.setRazao_social_fornecedor(this.razao_social_fornecedor);
        this.objFornecedor.setNome_fantasia_fornecedor(this.nome_fantasia_fornecedor);
        this.objFornecedor.setEndereco_fornecedor(this.endereco_fornecedor);
        this.objFornecedor.setTelefone_fornecedor(this.telefone_fornecedor);
        this.objFornecedor.setEmail_fornecedor(this.email_fornecedor);
        this.objFornecedor.setAtivo(Boolean.valueOf(this.ativo));
        this.objFornecedorDao.salvarFornecedor(this.objFornecedor);
        request.setAttribute("mensagem", "Fornecedor cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_fornecedor", this.id_fornecedor);
        request.setAttribute("cnpj_fornecedor", this.cnpj_fornecedor);
        request.setAttribute("razao_social_fornecedor", this.razao_social_fornecedor);
        request.setAttribute("nome_fantasia_fornecedor", this.nome_fantasia_fornecedor);
        request.setAttribute("endereco_fornecedor", this.endereco_fornecedor);
        request.setAttribute("telefone_fornecedor", this.telefone_fornecedor);
        request.setAttribute("email_fornecedor", this.email_fornecedor);
        request.setAttribute("ativo", this.ativo);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objFornecedor.setId_fornecedor(Integer.valueOf(this.id_fornecedor));
        this.objFornecedor.setCnpj_fornecedor(this.cnpj_fornecedor);
        this.objFornecedor.setRazao_social_fornecedor(this.razao_social_fornecedor);
        this.objFornecedor.setNome_fantasia_fornecedor(this.nome_fantasia_fornecedor);
        this.objFornecedor.setEndereco_fornecedor(this.endereco_fornecedor);
        this.objFornecedor.setTelefone_fornecedor(this.telefone_fornecedor);
        this.objFornecedor.setEmail_fornecedor(this.email_fornecedor);
        this.objFornecedor.setAtivo(Boolean.valueOf(this.ativo));
        this.objFornecedorDao.alterarFornecedor(this.objFornecedor);
        request.setAttribute("mensagem", "Cadastro da cidade alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_fornecedor", this.id_fornecedor);
        request.setAttribute("cnpj_fornecedor", this.cnpj_fornecedor);
        request.setAttribute("razao_social_fornecedor", this.razao_social_fornecedor);
        request.setAttribute("nome_fantasia_fornecedor", this.nome_fantasia_fornecedor);
        request.setAttribute("endereco_fornecedor", this.endereco_fornecedor);
        request.setAttribute("telefone_fornecedor", this.telefone_fornecedor);
        request.setAttribute("email_fornecedor", this.email_fornecedor);
        request.setAttribute("ativo", this.ativo);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.objFornecedor.setId_fornecedor(Integer.parseInt(this.id_fornecedor));
        this.objFornecedor.setCnpj_fornecedor(this.cnpj_fornecedor);
        this.objFornecedor.setRazao_social_fornecedor(this.razao_social_fornecedor);
        this.objFornecedor.setNome_fantasia_fornecedor(this.nome_fantasia_fornecedor);
        this.objFornecedor.setEndereco_fornecedor(this.endereco_fornecedor);
        this.objFornecedor.setTelefone_fornecedor(this.telefone_fornecedor);
        this.objFornecedor.setEmail_fornecedor(this.email_fornecedor);
        this.objFornecedor.setAtivo(Boolean.valueOf(this.ativo));
        this.objFornecedorDao.excluirFornecedor(this.objFornecedor);
        request.setAttribute("mensagem", "Cadastro do fornecedor excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("cnpj_fornecedor", "");
        request.setAttribute("razao_social_fornecedor", "");
        request.setAttribute("nome_fantasia_fornecedor", "");
        request.setAttribute("endereco_fornecedor", "");
        request.setAttribute("telefone_fornecedor", "");
        request.setAttribute("email_fornecedor", "");
        request.setAttribute("ativo", "1");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        List<Fornecedor> listaFornecedor = this.objFornecedorDao.buscarTodosFornecedores();
        request.setAttribute("listaFornecedor", listaFornecedor);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFornecedor.jsp");
        dispatcher.forward(request, response);
    }

}
