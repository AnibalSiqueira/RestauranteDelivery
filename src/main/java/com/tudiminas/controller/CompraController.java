package com.tudiminas.controller;

import com.tudiminas.model.dao.CompraDao;
import com.tudiminas.model.entity.Compra;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.List;

@WebServlet(WebConstant.BASE_PATH + "/CompraController")
public class CompraController extends HttpServlet {

  String id_compra;
  String id_fornecedor;
  String data_compra;
  String valor_total;
  String numero_nota_fiscal;
  String status_compra;

  private Compra objCompra;
  private CompraDao objCompraDao;

  @Override
  public void init() throws ServletException {
    this.objCompra = new Compra();
    this.objCompraDao = new CompraDao();
  }

  @Override
  public void doGet(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    try {
      String opcao = rq.getParameter("opcao");
      if (opcao == null || opcao.isEmpty()) {
        opcao = "cadastrar";
      }

      this.id_compra = rq.getParameter("id_compra");
      this.id_fornecedor = rq.getParameter("id_fornecedor");
      this.data_compra = rq.getParameter("data_compra");
      this.valor_total = rq.getParameter("valor_total");
      this.numero_nota_fiscal = rq.getParameter("numero_nota_fiscal");
      this.status_compra = rq.getParameter("status_compra");

      switch (opcao) {

        case "cadastrar":
          cadastrar(rq, rp);
          break;
        case "confirmarAlterar":
          alterar(rq, rp);
          break;
        case "executarAlterar":
          executarAlterar(rq, rp);
          break;
        case "confirmarExcluir":
          excluir(rq, rp);
          break;
        case "executarExcluir":
          executarExcluir(rq, rp);
          break;
        case "cancelar":
          cancelar(rq, rp);
          break;
        default:
          throw new IllegalArgumentException("Opção invalida: " + opcao);
      }

    } catch (NumberFormatException nfe) {
      rp.getWriter().println("Erro: " + nfe);
    } catch (IllegalArgumentException iae) {
      rp.getWriter().println("Erro: " + iae);
    }
  }

  protected void cadastrar(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    objCompra.getFornecedor().setId_fornecedor(Integer.parseInt(id_fornecedor));
    objCompra.setData_compra(LocalDateTime.parse(data_compra));
    objCompra.setValor_total(Double.parseDouble(valor_total));
    objCompra.setNumero_nota_fiscal(numero_nota_fiscal);
    objCompra.setStatus_compra(status_compra);
    objCompraDao.salvarCompra(objCompra);
    rq.setAttribute("mensagem", "Compra cadastrada com sucesso!");
    this.encaminharPagina(rq, rp);
  }

  protected void alterar(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    rq.setAttribute("opcao", "executarAlterar");
    rq.setAttribute("id_compra", this.id_compra);
    rq.setAttribute("id_fornecedor", this.id_fornecedor);
    rq.setAttribute("data_compra", this.data_compra);
    rq.setAttribute("valor_total", this.valor_total);
    rq.setAttribute("numero_nota_fiscal", this.numero_nota_fiscal);
    rq.setAttribute("status_compra", this.status_compra);
    rq.setAttribute("mensagem", "Edite os dados e clique em salvar");
    this.encaminharPagina(rq, rp);
  }

  protected void executarAlterar(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    this.objCompra.setId_compra(Integer.parseInt(id_compra));
    this.objCompra.getFornecedor().setId_fornecedor(Integer.parseInt(id_fornecedor));
    this.objCompra.setData_compra(LocalDateTime.parse(data_compra));
    this.objCompra.setValor_total(Double.parseDouble(valor_total));
    this.objCompra.setNumero_nota_fiscal(numero_nota_fiscal);
    this.objCompra.setStatus_compra(status_compra);
    this.objCompraDao.alterarCompra(objCompra);
    rq.setAttribute("mensagem", "Compra alterada com sucesso");
    this.encaminharPagina(rq, rp);
  }

  protected void excluir(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    rq.setAttribute("opcao", "executarExcluir");
    rq.setAttribute("id_compra", this.id_compra);
    rq.setAttribute("id_fornecedor", this.id_fornecedor);
    rq.setAttribute("data_compra", this.data_compra);
    rq.setAttribute("valor_total", this.valor_total);
    rq.setAttribute("numero_nota_fiscal", this.numero_nota_fiscal);
    rq.setAttribute("status_compra", this.status_compra);
    rq.setAttribute("mensagem", "Edite os dados e clique em salvar");
    this.encaminharPagina(rq, rp);
  }

  protected void executarExcluir(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    this.objCompra.setId_compra(Integer.parseInt(id_compra));
    this.objCompraDao.excluirCompra(objCompra);
    rq.setAttribute("mensagem", "Compra excluida com sucesso");
    this.encaminharPagina(rq, rp);
  }

  protected void cancelar(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    rq.setAttribute("opcao", "cadastrar");
    rq.setAttribute("id_compra", "");
    rq.setAttribute("id_fornecedor", "");
    rq.setAttribute("data_compra", "");
    rq.setAttribute("valor_total", "");
    rq.setAttribute("numero_nota_fiscal", "");
    rq.setAttribute("status_compra", "");
    rq.setAttribute("mensagem", "");
    this.encaminharPagina(rq, rp);
  }

  protected void encaminharPagina(HttpServletRequest rq, HttpServletResponse rp) throws ServletException, IOException {
    List<Compra> listaCompra = this.objCompraDao.buscarTodasCompras();
    rq.setAttribute("listaCompra", listaCompra);
    RequestDispatcher dispatcher = rq.getRequestDispatcher("/CadastroCompra.jsp");
    dispatcher.forward(rq, rp);
  }
}
