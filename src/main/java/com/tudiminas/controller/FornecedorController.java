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

    private FornecedorDao objFornecedorDao;

    @Override
    public void init() throws ServletException {
        this.objFornecedorDao = new FornecedorDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_fornecedor = rq.getParameter("id_fornecedor");
            String cnpj_fornecedor = rq.getParameter("cnpj_fornecedor");
            String razao_social_fornecedor = rq.getParameter("razao_social_fornecedor");
            String nome_fantasia_fornecedor = rq.getParameter("nome_fantasia_fornecedor");
            String endereco_fornecedor = rq.getParameter("endereco_fornecedor");
            String telefone_fornecedor = rq.getParameter("telefone_fornecedor");
            String email_fornecedor = rq.getParameter("email_fornecedor");
            String ativo = rq.getParameter("ativo");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp, cnpj_fornecedor, razao_social_fornecedor, nome_fantasia_fornecedor,
                        endereco_fornecedor, telefone_fornecedor, email_fornecedor, ativo);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp, id_fornecedor, cnpj_fornecedor, razao_social_fornecedor,
                        nome_fantasia_fornecedor, endereco_fornecedor, telefone_fornecedor, email_fornecedor, ativo);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp, id_fornecedor, cnpj_fornecedor, razao_social_fornecedor,
                        nome_fantasia_fornecedor, endereco_fornecedor, telefone_fornecedor, email_fornecedor, ativo);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp, id_fornecedor, cnpj_fornecedor, razao_social_fornecedor,
                        nome_fantasia_fornecedor, endereco_fornecedor, telefone_fornecedor, email_fornecedor, ativo);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp, id_fornecedor);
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
                             String cnpj_fornecedor, String razao_social_fornecedor, String nome_fantasia_fornecedor,
                             String endereco_fornecedor, String telefone_fornecedor, String email_fornecedor,
                             String ativo)
        throws ServletException, IOException {
        Fornecedor objFornecedor = new Fornecedor();
        objFornecedor.setCnpj_fornecedor(cnpj_fornecedor);
        objFornecedor.setRazao_social_fornecedor(razao_social_fornecedor);
        objFornecedor.setNome_fantasia_fornecedor(nome_fantasia_fornecedor);
        objFornecedor.setEndereco_fornecedor(endereco_fornecedor);
        objFornecedor.setTelefone_fornecedor(telefone_fornecedor);
        objFornecedor.setEmail_fornecedor(email_fornecedor);
        objFornecedor.setAtivo(Boolean.valueOf(ativo));
        this.objFornecedorDao.salvarFornecedor(objFornecedor);
        request.setAttribute("mensagem", "Fornecedor cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_fornecedor, String cnpj_fornecedor, String razao_social_fornecedor,
                                    String nome_fantasia_fornecedor, String endereco_fornecedor,
                                    String telefone_fornecedor, String email_fornecedor, String ativo)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_fornecedor", id_fornecedor);
        request.setAttribute("cnpj_fornecedor", cnpj_fornecedor);
        request.setAttribute("razao_social_fornecedor", razao_social_fornecedor);
        request.setAttribute("nome_fantasia_fornecedor", nome_fantasia_fornecedor);
        request.setAttribute("endereco_fornecedor", endereco_fornecedor);
        request.setAttribute("telefone_fornecedor", telefone_fornecedor);
        request.setAttribute("email_fornecedor", email_fornecedor);
        request.setAttribute("ativo", ativo);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_fornecedor, String cnpj_fornecedor, String razao_social_fornecedor,
                                   String nome_fantasia_fornecedor, String endereco_fornecedor,
                                   String telefone_fornecedor, String email_fornecedor, String ativo)
        throws ServletException, IOException {
        Fornecedor objFornecedor = new Fornecedor();
        objFornecedor.setId_fornecedor(Integer.valueOf(id_fornecedor));
        objFornecedor.setCnpj_fornecedor(cnpj_fornecedor);
        objFornecedor.setRazao_social_fornecedor(razao_social_fornecedor);
        objFornecedor.setNome_fantasia_fornecedor(nome_fantasia_fornecedor);
        objFornecedor.setEndereco_fornecedor(endereco_fornecedor);
        objFornecedor.setTelefone_fornecedor(telefone_fornecedor);
        objFornecedor.setEmail_fornecedor(email_fornecedor);
        objFornecedor.setAtivo(Boolean.valueOf(ativo));
        this.objFornecedorDao.alterarFornecedor(objFornecedor);
        request.setAttribute("mensagem", "Cadastro do fornecedor alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_fornecedor, String cnpj_fornecedor, String razao_social_fornecedor,
                                    String nome_fantasia_fornecedor, String endereco_fornecedor,
                                    String telefone_fornecedor, String email_fornecedor, String ativo)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_fornecedor", id_fornecedor);
        request.setAttribute("cnpj_fornecedor", cnpj_fornecedor);
        request.setAttribute("razao_social_fornecedor", razao_social_fornecedor);
        request.setAttribute("nome_fantasia_fornecedor", nome_fantasia_fornecedor);
        request.setAttribute("endereco_fornecedor", endereco_fornecedor);
        request.setAttribute("telefone_fornecedor", telefone_fornecedor);
        request.setAttribute("email_fornecedor", email_fornecedor);
        request.setAttribute("ativo", ativo);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_fornecedor)
        throws ServletException, IOException {
        Fornecedor objFornecedor = new Fornecedor();
        objFornecedor.setId_fornecedor(Integer.parseInt(id_fornecedor));
        this.objFornecedorDao.excluirFornecedor(objFornecedor);
        request.setAttribute("mensagem", "Cadastro do fornecedor excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("cnpj_fornecedor", "");
        request.setAttribute("razao_social_fornecedor", "");
        request.setAttribute("nome_fantasia_fornecedor", "");
        request.setAttribute("endereco_fornecedor", "");
        request.setAttribute("telefone_fornecedor", "");
        request.setAttribute("email_fornecedor", "");
        request.setAttribute("ativo", "true");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        List<Fornecedor> listaFornecedor = this.objFornecedorDao.buscarTodosFornecedores();
        request.setAttribute("listaFornecedor", listaFornecedor);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroFornecedor.jsp");
        dispatcher.forward(request, response);
    }

}
