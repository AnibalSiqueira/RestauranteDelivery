package com.tudiminas.controller;

import com.tudiminas.model.dao.ClienteDao;
import com.tudiminas.model.entity.Cliente;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/ClienteController")
public class ClienteController extends HttpServlet {

    private ClienteDao objClienteDao;

    @Override
    public void init() throws ServletException {
        this.objClienteDao = new ClienteDao();
    }

    @Override
    protected void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
        try {
            String opcao = rq.getParameter("opcao");
            if (opcao == null || opcao.isEmpty()) {
                opcao = "cadastrar";
            }

            // Parametros lidos em variaveis locais (thread-safe): servlets sao multithread
            String id_cliente = rq.getParameter("id_cliente");
            String nome_cliente = rq.getParameter("nome_cliente");
            String telefone_cliente = rq.getParameter("telefone_cliente");
            String email_cliente = rq.getParameter("email_cliente");
            String endereco_cliente = rq.getParameter("endereco_cliente");
            String ativo = rq.getParameter("ativo");

            switch (opcao) {
                case "cadastrar":
                    this.cadastrar(rq, rp, nome_cliente, telefone_cliente, email_cliente, endereco_cliente, ativo);
                    break;
                case "confirmarAlterar":
                    this.confirmarAlterar(rq, rp, id_cliente, nome_cliente, telefone_cliente, email_cliente, endereco_cliente, ativo);
                    break;
                case "executarAlterar":
                    this.executarAlterar(rq, rp, id_cliente, nome_cliente, telefone_cliente, email_cliente, endereco_cliente, ativo);
                    break;
                case "confirmarExcluir":
                    this.confirmarExcluir(rq, rp, id_cliente, nome_cliente, telefone_cliente, email_cliente, endereco_cliente, ativo);
                    break;
                case "executarExcluir":
                    this.executarExcluir(rq, rp, id_cliente);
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
                             String nome_cliente, String telefone_cliente, String email_cliente,
                             String endereco_cliente, String ativo)
        throws ServletException, IOException {
        Cliente objCliente = new Cliente();
        objCliente.setNome_cliente(nome_cliente);
        objCliente.setTelefone_cliente(telefone_cliente);
        objCliente.setEmail_cliente(email_cliente);
        objCliente.setEndereco_cliente(endereco_cliente);
        objCliente.setAtivo(Boolean.valueOf(ativo));
        this.objClienteDao.salvarCliente(objCliente);
        request.setAttribute("mensagem", "Cliente cadastrado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarAlterar(HttpServletRequest request, HttpServletResponse response,
                                    String id_cliente, String nome_cliente, String telefone_cliente,
                                    String email_cliente, String endereco_cliente, String ativo)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarAlterar");
        request.setAttribute("id_cliente", id_cliente);
        request.setAttribute("nome_cliente", nome_cliente);
        request.setAttribute("telefone_cliente", telefone_cliente);
        request.setAttribute("email_cliente", email_cliente);
        request.setAttribute("endereco_cliente", endereco_cliente);
        request.setAttribute("ativo", ativo);
        request.setAttribute("mensagem", "Edite os dados e clique no botão Salvar");
        this.encaminharPagina(request, response);
    }

    protected void executarAlterar(HttpServletRequest request, HttpServletResponse response,
                                   String id_cliente, String nome_cliente, String telefone_cliente,
                                   String email_cliente, String endereco_cliente, String ativo)
        throws ServletException, IOException {
        Cliente objCliente = new Cliente();
        objCliente.setId_cliente(Integer.valueOf(id_cliente));
        objCliente.setNome_cliente(nome_cliente);
        objCliente.setTelefone_cliente(telefone_cliente);
        objCliente.setEmail_cliente(email_cliente);
        objCliente.setEndereco_cliente(endereco_cliente);
        objCliente.setAtivo(Boolean.valueOf(ativo));
        this.objClienteDao.alterarCliente(objCliente);
        request.setAttribute("mensagem", "Cadastro do cliente alterado com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void confirmarExcluir(HttpServletRequest request, HttpServletResponse response,
                                    String id_cliente, String nome_cliente, String telefone_cliente,
                                    String email_cliente, String endereco_cliente, String ativo)
        throws ServletException, IOException {
        request.setAttribute("opcao", "executarExcluir");
        request.setAttribute("id_cliente", id_cliente);
        request.setAttribute("nome_cliente", nome_cliente);
        request.setAttribute("telefone_cliente", telefone_cliente);
        request.setAttribute("email_cliente", email_cliente);
        request.setAttribute("endereco_cliente", endereco_cliente);
        request.setAttribute("ativo", ativo);
        request.setAttribute("mensagem", "Clique no botão Salvar para excluir");
        this.encaminharPagina(request, response);
    }

    protected void executarExcluir(HttpServletRequest request, HttpServletResponse response,
                                   String id_cliente)
        throws ServletException, IOException {
        Cliente objCliente = new Cliente();
        objCliente.setId_cliente(Integer.parseInt(id_cliente));
        this.objClienteDao.excluirCliente(objCliente);
        request.setAttribute("mensagem", "Cadastro do cliente excluído com sucesso!");
        this.encaminharPagina(request, response);
    }

    protected void cancelar(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        request.setAttribute("opcao", "cadastrar");
        request.setAttribute("nome_cliente", "");
        request.setAttribute("telefone_cliente", "");
        request.setAttribute("email_cliente", "");
        request.setAttribute("endereco_cliente", "");
        request.setAttribute("ativo", "true");
        this.encaminharPagina(request, response);
    }

    protected void encaminharPagina(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException {
        List<Cliente> listaClientes = this.objClienteDao.buscarTodosClientes();
        request.setAttribute("listaClientes", listaClientes);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/CadastroCliente.jsp");
        dispatcher.forward(request, response);
    }

}
