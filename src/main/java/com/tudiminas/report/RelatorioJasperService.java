package com.tudiminas.report;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

import net.sf.jasperreports.engine.JREmptyDataSource;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.JRResultSetDataSource;
import net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter;
import net.sf.jasperreports.export.SimpleExporterInput;
import net.sf.jasperreports.export.SimpleOutputStreamExporterOutput;
import net.sf.jasperreports.export.SimpleXlsxReportConfiguration;

/**
 * Abordagem 1 – Relatórios com <b>JasperReports</b>.
 *
 * <p>Fluxo (declarativo, baseado em templates <code>.jrxml</code>):</p>
 * <ol>
 *   <li>Carrega/compila o template JRXML ({@link JasperCompileManager});</li>
 *   <li>Preenche o relatório com dados do banco via JDBC ({@link JasperFillManager}) ou
 *       via {@link JRResultSetDataSource};</li>
 *   <li>Exporta para <b>PDF</b> ({@link JasperExportManager}) ou <b>Excel (.xlsx)</b>
 *       ({@link JRXlsxExporter}).</li>
 * </ol>
 *
 * <p>Os templates ficam em {@code src/main/reports/jasper} e expõem os parâmetros
 * {@code dataInicial} e {@code dataFinal} (tipo {@link java.sql.Timestamp}) usados
 * nos relatórios de vendas/faturamento/compras/clientes.</p>
 */
public class RelatorioJasperService {

    private static final Path JRXML_DIR = Paths.get("src", "main", "reports", "jasper");
    private static final Path SAIDA_DIR = Paths.get(System.getProperty("relatorios.saida.dir", "/tmp/opencode/relatorios"), "abordagem1_jasper");

    public RelatorioJasperService() throws JRException, SQLException, IOException, ClassNotFoundException {
        Files.createDirectories(SAIDA_DIR);
        // garante que o driver esteja carregado
        Class.forName("com.mysql.cj.jdbc.Driver");
    }

    /* =====================================================================
     * Helpers
     * ===================================================================== */

    private Path jrxmlPath(String nomeArquivoJrxml) {
        return JRXML_DIR.resolve(nomeArquivoJrxml);
    }

    private Path saida(String nomeBase, String extensao) {
        return SAIDA_DIR.resolve(nomeBase + extensao);
    }

    /** Carrega e compila um template JRXML a cada execução (modo desenvolvimento). */
    private JasperReport compilar(String nomeArquivoJrxml) throws JRException {
        Path jrxml = jrxmlPath(nomeArquivoJrxml);
        if (!Files.exists(jrxml)) {
            throw new JRException("Template JRXML não encontrado: " + jrxml.toAbsolutePath());
        }
        return JasperCompileManager.compileReport(jrxml.toString());
    }

    /* =====================================================================
     * Exportação PDF (Abordagem 1)
     * ===================================================================== */

    /**
     * Gera um relatório em PDF a partir de um template JRXML preenchido com
     * dados vindos diretamente do banco de dados (conexão JDBC).
     *
     * @param nomeArquivoJrxml nome do arquivo .jrxml (ex: "relatorio_1_vendas_por_regiao.jrxml")
     * @param parametros       parâmetros do JasperReports (dataInicial, dataFinal, etc.)
     * @param nomeArquivoSaida nome base do arquivo de saída (sem extensão)
     * @return caminho absoluto do PDF gerado
     * @throws JRException  se houver erro de compilação/preenchimento do Jasper
     * @throws SQLException se houver erro de conexão com o banco
     */
    public String gerarPdf(String nomeArquivoJrxml, Map<String, Object> parametros,
                           String nomeArquivoSaida) throws JRException, SQLException {
        JasperReport relatorio = compilar(nomeArquivoJrxml);
        try (Connection con = ConexaoRelatorio.getConnection()) {
            JasperPrint impressao = JasperFillManager.fillReport(relatorio, parametros, con);
            Path out = saida(nomeArquivoSaida, ".pdf");
            JasperExportManager.exportReportToPdfFile(impressao, out.toString());
            return out.toAbsolutePath().toString();
        }
    }

    /**
     * Gera um relatório em PDF a partir de uma fonte de dados já materializada
     * (útil quando os dados foram consultados pelo repositório programático).
     */
    public String gerarPdfDeDataSource(String nomeArquivoJrxml, JRResultSetDataSource ds,
                                       Map<String, Object> parametros, String nomeArquivoSaida)
            throws JRException {
        JasperReport relatorio = compilar(nomeArquivoJrxml);
        JasperPrint impressao = JasperFillManager.fillReport(relatorio, parametros, ds);
        Path out = saida(nomeArquivoSaida, ".pdf");
        JasperExportManager.exportReportToPdfFile(impressao, out.toString());
        return out.toAbsolutePath().toString();
    }

    /* =====================================================================
     * Exportação Excel (Abordagem 1)
     * ===================================================================== */

    /**
     * Gera o mesmo relatório preenchido em planilha Excel (.xlsx).
     *
     * @param nomeArquivoJrxml nome do template .jrxml
     * @param parametros       parâmetros do JasperReports
     * @param nomeArquivoSaida nome base do arquivo de saída (sem extensão)
     * @return caminho absoluto do XLSX gerado
     * @throws JRException  se houver erro no Jasper
     * @throws SQLException se houver erro de conexão com o banco
     */
    public String gerarExcel(String nomeArquivoJrxml, Map<String, Object> parametros,
                             String nomeArquivoSaida) throws JRException, SQLException {
        JasperReport relatorio = compilar(nomeArquivoJrxml);
        try (Connection con = ConexaoRelatorio.getConnection()) {
            JasperPrint impressao = JasperFillManager.fillReport(relatorio, parametros, con);
            Path out = saida(nomeArquivoSaida, ".xlsx");
            JRXlsxExporter exporter = new JRXlsxExporter();
            exporter.setExporterInput(new SimpleExporterInput(impressao));
            exporter.setExporterOutput(new SimpleOutputStreamExporterOutput(out.toString()));
            SimpleXlsxReportConfiguration config = new SimpleXlsxReportConfiguration();
            config.setDetectCellType(true);
            config.setCollapseRowSpan(false);
            config.setWhitePageBackground(false);
            exporter.setConfiguration(config);
            exporter.exportReport();
            return out.toAbsolutePath().toString();
        }
    }

    /**
     * Gera PDF e Excel de um mesmo relatório em uma única chamada.
     */
    public String[] gerarPdfEExcel(String nomeArquivoJrxml, Map<String, Object> parametros,
                                   String nomeArquivoSaida) throws JRException, SQLException {
        String pdf = gerarPdf(nomeArquivoJrxml, parametros, nomeArquivoSaida);
        String xlsx = gerarExcel(nomeArquivoJrxml, parametros, nomeArquivoSaida);
        return new String[]{pdf, xlsx};
    }

    public Path getSaidaDir() {
        return SAIDA_DIR.toAbsolutePath();
    }
}
