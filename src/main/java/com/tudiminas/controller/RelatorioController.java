package com.tudiminas.controller;

import com.tudiminas.report.RelatorioJasperService;
import com.tudiminas.report.RelatorioProgramaticoService;
import com.tudiminas.service.WebConstant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
/* JasperReports */
import net.sf.jasperreports.engine.JRException;

/**
 * Controller for generating reports using both approaches:
 * Approach 1: JasperReports with .jrxml templates (PDF/Excel export)
 * Approach 3: Programmatic reports with Apache POI (Excel) and iText (PDF)
 */
@WebServlet(WebConstant.BASE_PATH + "/RelatorioController")
public class RelatorioController extends HttpServlet {

    private RelatorioJasperService jasperService;
    private RelatorioProgramaticoService programmaticService;

    @Override
    public void init() throws ServletException {
        try {
            jasperService = new RelatorioJasperService();
            programmaticService = new RelatorioProgramaticoService();
        } catch (Exception e) {
            throw new ServletException("Erro ao inicializar serviços de relatório", e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String acao = request.getParameter("acao");
        String formato = request.getParameter("formato");
        String relatorioIdx = request.getParameter("relatorio");

        if (acao == null || acao.isEmpty()) {
            acao = "listar";
        }

        switch (acao) {
            case "listar":
                listarReportes(request, response);
                break;
            case "gerar":
                gerarRelatorio(request, response, formato, relatorioIdx);
                break;
            default:
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Ação inválida: " + acao);
        }
    }

    private void listarReportes(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String[] reportes = {
            "1 - Vendas por Regiao (Bairro)",
            "2 - Top 10 Produtos Mais Vendidos",
            "3 - Faturamento Mensal e Lucro Bruto",
            "4 - Estoque Critico (Ingredientes abaixo do minimo)",
            "5 - Compras por Fornecedor",
            "6 - Pedidos por Status (Operacional)",
            "7 - RH: Folha de Pagamento por Cargo",
            "8 - Fluxo de Caixa por Tipo e Mes",
            "9 - Faturamento por Forma de Pagamento",
            "10 - Clientes Mais Frequentes (Fidelidade)"
        };
        request.setAttribute("reportes", reportes);
        request.getRequestDispatcher("/relatorios.jsp").forward(request, response);
    }

    private void gerarRelatorio(HttpServletRequest request, HttpServletResponse response, String formato, String relatorioIdx)
            throws ServletException, IOException {
        if (relatorioIdx == null || relatorioIdx.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Parâmetro relatorio ausente");
            return;
        }

        int idx = Integer.parseInt(relatorioIdx);
        if (idx < 1 || idx > 10) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Relatório inválido");
            return;
        }

        try {
            // Approach 1: JasperReports
            if ("jasperPDF".equalsIgnoreCase(formato) || "jasper".equalsIgnoreCase(formato)) {
                // Gerar PDF via JasperReports service
                String nomeJrxml = "/home/loki/Projetos/RestauranteDelivery/src/main/reports/jasper/relatorio_" + idx + "_vendas_por_regiao.jrxml";
                Map<String, Object> parametros = gerarParametros(idx);
                String caminhoPdf = jasperService.gerarPdf(nomeJrxml, parametros, "relatorio_" + idx);
                servirArquivo(response, caminhoPdf, "application/pdf", "relatorio_" + idx + "_pdf.pdf");
            } else if ("jasperExcel".equalsIgnoreCase(formato)) {
                String nomeJrxml = "/home/loki/Projetos/RestauranteDelivery/src/main/reports/jasper/relatorio_" + idx + "_vendas_por_regiao.jrxml";
                Map<String, Object> parametros = gerarParametros(idx);
                String caminhoXlsx = jasperService.gerarExcel(nomeJrxml, parametros, "relatorio_" + idx);
                servirArquivo(response, caminhoXlsx, "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "relatorio_" + idx + "_excel.xlsx");
            }
            // Approach 3: Programmatic
            else if ("programaticoPDF".equalsIgnoreCase(formato)) {
                programmaticService.gerarPdf(idx, response);
            } else if ("programaticoExcel".equalsIgnoreCase(formato)) {
                programmaticService.gerarExcel(idx, response);
            }
        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Erro ao gerar relatório: " + e.getMessage());
        }
    }

    private Map<String, Object> gerarParametros(int idx) {
        Map<String, Object> params = new HashMap<>();
        params.put("dataInicial", java.sql.Timestamp.valueOf("2024-01-01 00:00:00"));
        params.put("dataFinal", java.sql.Timestamp.valueOf("2024-12-31 23:59:59"));
        return params;
    }

    private void servirArquivo(HttpServletResponse response, String caminho, String contentType, String filename)
            throws IOException {
        File file = new File(caminho);
        if (file.exists()) {
            response.setContentType(contentType);
            try {
                response.setHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");
                FileInputStream fis = new FileInputStream(file);
                BufferedInputStream bis = new BufferedInputStream(fis);
                OutputStream os = response.getOutputStream();
                byte[] buffer = new byte[8192];
                int bytesRead;
                while ((bytesRead = bis.read(buffer)) != -1) {
                    os.write(buffer, 0, bytesRead);
                }
                os.flush();
                bis.close();
                fis.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Arquivo não gerado: " + caminho);
        }
    }
}
