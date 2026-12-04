package com.tudiminas.report;

import java.io.BufferedInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.Timestamp;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;

import jakarta.servlet.http.HttpServletResponse;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * Abordagem 3 – Relatórios construídos <b>passo a passo de forma programática</b>,
 * com bibliotecas Java (sem templates <code>.jrxml</code>).
 *
 * <p>Fluxo, para cada um dos 10 relatórios:</p>
 * <ol>
 *   <li>Definir parâmetros (período de dados).</li>
 *   <li>Consultar o banco via JDBC ({@link RepositorioRelatorios#consultar}).</li>
 *   <li>Validar/normalizar os dados (tratamento de nulos, formatação monetária).</li>
 *   <li>Montar o layout: cabeçalho/título, blocos de <b>indicadores</b> (KPIs) e
 *       <b>tabela</b> detalhada.</li>
 *   <li>Exportar para <b>PDF</b> (iText 7) e <b>Excel</b> (Apache POI).</li>
 * </ol>
 *
 * <p>Ao contrário da Abordagem 1 (JasperReports, declarativa/visual), aqui a
 * estrutura do documento é montada instrução a instrução em código Java, o que
 * oferece controle total sobre formatação, cores, ordenação e cálculo de KPIs.</p>
 */
public class RelatorioProgramaticoService {

    private static final Locale PT_BR = new Locale("pt", "BR");
    private static final NumberFormat MOEDA = NumberFormat.getCurrencyInstance(PT_BR);
    private static final NumberFormat NUMERO = NumberFormat.getNumberInstance(PT_BR);
    private static final SimpleDateFormat DATA_HORA = new SimpleDateFormat("dd/MM/yyyy HH:mm");
    private static final SimpleDateFormat DATA = new SimpleDateFormat("dd/MM/yyyy");

    private static final Color AZUL_ESCURO = new DeviceRgb(31, 56, 100);
    private static final Color AZUL_MEDIO = new DeviceRgb(70, 130, 180);
    private static final Color CINZA_CLARO = new DeviceRgb(235, 240, 245);
    private static final Color CINZA_TEXTO = new DeviceRgb(90, 90, 90);
    private static final Color BRANCO = new DeviceRgb(255, 255, 255);

    private static final Path SAIDA_DIR = Paths.get(System.getProperty("relatorios.saida.dir", "/tmp/opencode/relatorios"), "abordagem3_programatico");

    public RelatorioProgramaticoService() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        Files.createDirectories(SAIDA_DIR);
    }

    /* =====================================================================
     * Utilitários de formatação
     * ===================================================================== */

    private static String moeda(Object v) {
        return MOEDA.format(v == null ? 0 : v);
    }

    private static String numero(Object v) {
        return NUMERO.format(v == null ? 0 : v);
    }

    private static String data(Object v) {
        if (v == null) return "-";
        if (v instanceof java.sql.Date d) return DATA.format(d);
        if (v instanceof Timestamp t) return DATA_HORA.format(t);
        return String.valueOf(v);
    }

    private static String texto(Object v) {
        return v == null ? "" : String.valueOf(v);
    }

    /* =====================================================================
     * Builders genéricos de documento (PDF + Excel)
     * ===================================================================== */

    /**
     * Gera PDF com título, indicadores (KPIs) e tabela detalhada.
     */
    private void gerarPDF(String nomeArquivo, String titulo, String subtitulo,
                          List<Map<String, String>> indicadores,
                          List<String> colunas, List<List<String>> linhas) throws Exception {
        Path out = SAIDA_DIR.resolve(nomeArquivo + ".pdf");
        try (PdfDocument pdf = new PdfDocument(new PdfWriter(out.toFile()));
             Document doc = new Document(pdf, PageSize.A4.rotate())) {

            PdfFont fonteTitulo = PdfFontFactory.createFont();
            PdfFont fonteCorpo = PdfFontFactory.createFont();

            // Título
            doc.add(new Paragraph(titulo)
                    .setFont(fonteTitulo)
                    .setFontSize(16)
                    .setBold()
                    .setFontColor(AZUL_ESCURO)
                    .setMarginBottom(4));
            if (subtitulo != null && !subtitulo.isBlank()) {
                doc.add(new Paragraph(subtitulo)
                        .setFont(fonteCorpo)
                        .setFontSize(9)
                        .setFontColor(CINZA_TEXTO)
                        .setMarginBottom(10));
            }

            // Indicadores (KPIs) em uma linha de tabelas pequenas
            if (indicadores != null && !indicadores.isEmpty()) {
                Table kpi = new Table(UnitValue.createPercentArray(indicadores.size()))
                        .useAllAvailableWidth();
                for (Map<String, String> k : indicadores) {
                    Cell c = new Cell()
                            .add(new Paragraph(k.get("valor"))
                                    .setFont(fonteCorpo).setFontSize(13).setBold()
                                    .setFontColor(AZUL_ESCURO)
                                    .setTextAlignment(TextAlignment.CENTER))
                            .add(new Paragraph(k.get("rotulo"))
                                    .setFont(fonteCorpo).setFontSize(7.5f)
                                    .setFontColor(CINZA_TEXTO)
                                    .setTextAlignment(TextAlignment.CENTER))
                            .setBackgroundColor(CINZA_CLARO)
                            .setPadding(4);
                    kpi.addCell(c);
                }
                doc.add(kpi);
                doc.add(new Paragraph(" ").setMarginBottom(6));
            }

            // Tabela detalhada
            if (colunas != null && !colunas.isEmpty()) {
                float[] larguras = new float[colunas.size()];
                for (int i = 0; i < colunas.size(); i++) larguras[i] = 1;
                Table tabela = new Table(UnitValue.createPercentArray(larguras))
                        .useAllAvailableWidth();
                // cabeçalho
                for (String col : colunas) {
                    tabela.addHeaderCell(new Cell()
                            .add(new Paragraph(col).setFont(fonteCorpo).setFontSize(8).setBold()
                                    .setFontColor(BRANCO)
                                    .setTextAlignment(TextAlignment.CENTER))
                            .setBackgroundColor(AZUL_MEDIO).setPadding(3));
                }
                // corpo
                for (List<String> linha : linhas) {
                    for (String celula : linha) {
                        tabela.addCell(new Cell()
                                .add(new Paragraph(celula).setFont(fonteCorpo).setFontSize(7.5f))
                                .setPadding(3));
                    }
                }
                doc.add(tabela);
            }

            doc.add(new Paragraph(" ")
                    .setMarginTop(8)
                    .setFont(fonteCorpo).setFontSize(7)
                    .setFontColor(CINZA_TEXTO)
                    .setTextAlignment(TextAlignment.RIGHT)
                    .add(new Paragraph("Tudiminas Delivery - Relatório gerencial gerado em "
                            + DATA_HORA.format(new java.util.Date()))));
        }
    }

    /**
     * Gera Excel (.xlsx) com título, indicadores e tabela detalhada.
     */
    private void gerarExcel(String nomeArquivo, String titulo, String subtitulo,
                            List<Map<String, String>> indicadores,
                            List<String> colunas, List<List<String>> linhas) throws Exception {
        Path out = SAIDA_DIR.resolve(nomeArquivo + ".xlsx");
        try (Workbook wb = new XSSFWorkbook()) {
            Sheet sheet = wb.createSheet("Relatorio");

            CellStyle estiloTitulo = wb.createCellStyle();
            Font fTitulo = wb.createFont();
            fTitulo.setBold(true);
            fTitulo.setFontHeightInPoints((short) 14);
            fTitulo.setColor(IndexedColors.DARK_BLUE.getIndex());
            estiloTitulo.setFont(fTitulo);

            CellStyle estiloSub = wb.createCellStyle();
            Font fSub = wb.createFont();
            fSub.setFontHeightInPoints((short) 9);
            fSub.setColor(IndexedColors.GREY_50_PERCENT.getIndex());
            estiloSub.setFont(fSub);

            CellStyle estiloKpiValor = wb.createCellStyle();
            Font fKpi = wb.createFont();
            fKpi.setBold(true);
            fKpi.setFontHeightInPoints((short) 11);
            fKpi.setColor(IndexedColors.DARK_BLUE.getIndex());
            estiloKpiValor.setFont(fKpi);
            estiloKpiValor.setAlignment(HorizontalAlignment.CENTER);

            CellStyle estiloKpiRotulo = wb.createCellStyle();
            Font fRot = wb.createFont();
            fRot.setFontHeightInPoints((short) 8);
            fRot.setColor(IndexedColors.GREY_50_PERCENT.getIndex());
            estiloKpiRotulo.setFont(fRot);
            estiloKpiRotulo.setAlignment(HorizontalAlignment.CENTER);

            CellStyle estiloCabecalho = wb.createCellStyle();
            Font fCab = wb.createFont();
            fCab.setBold(true);
            fCab.setColor(IndexedColors.WHITE.getIndex());
            estiloCabecalho.setFont(fCab);
            estiloCabecalho.setFillForegroundColor(IndexedColors.GREY_40_PERCENT.getIndex());
            estiloCabecalho.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            estiloCabecalho.setAlignment(HorizontalAlignment.CENTER);

            int linhaIdx = 0;
            Row r = sheet.createRow(linhaIdx++);
            r.createCell(0).setCellValue(titulo);
            r.getCell(0).setCellStyle(estiloTitulo);
            if (subtitulo != null && !subtitulo.isBlank()) {
                r = sheet.createRow(linhaIdx++);
                r.createCell(0).setCellValue(subtitulo);
                r.getCell(0).setCellStyle(estiloSub);
            }
            linhaIdx++; // linha em branco

            if (indicadores != null && !indicadores.isEmpty()) {
                Row valorRow = sheet.createRow(linhaIdx++);
                Row rotuloRow = sheet.createRow(linhaIdx++);
                int colIdx = 0;
                for (Map<String, String> k : indicadores) {
                    org.apache.poi.ss.usermodel.Cell cv = valorRow.createCell(colIdx);
                    cv.setCellValue(k.get("valor"));
                    cv.setCellStyle(estiloKpiValor);
                    org.apache.poi.ss.usermodel.Cell cr = rotuloRow.createCell(colIdx);
                    cr.setCellValue(k.get("rotulo"));
                    cr.setCellStyle(estiloKpiRotulo);
                    colIdx++;
                }
                linhaIdx++; // espaço após os KPIs
            }

            if (colunas != null && !colunas.isEmpty()) {
                Row cabec = sheet.createRow(linhaIdx++);
                for (int i = 0; i < colunas.size(); i++) {
                    org.apache.poi.ss.usermodel.Cell c = cabec.createCell(i);
                    c.setCellValue(colunas.get(i));
                    c.setCellStyle(estiloCabecalho);
                }
                for (List<String> linha : linhas) {
                    Row corpo = sheet.createRow(linhaIdx++);
                    for (int i = 0; i < linha.size(); i++) {
                        corpo.createCell(i).setCellValue(linha.get(i));
                    }
                }
                for (int i = 0; i < colunas.size(); i++) {
                    sheet.autoSizeColumn(i);
                }
            }

            try (FileOutputStream fos = new FileOutputStream(out.toFile())) {
                wb.write(fos);
            }
        }
    }

    /* =====================================================================
     * Conversão de List<Map<String,Object>> (JDBC) para estruturas de layout
     * ===================================================================== */

    private List<List<String>> montarLinhas(List<Map<String, Object>> dados, List<String> colunas) {
        List<List<String>> linhas = new java.util.ArrayList<>();
        for (Map<String, Object> m : dados) {
            List<String> linha = new java.util.ArrayList<>();
            for (String c : colunas) {
                linha.add(texto(m.get(c)));
            }
            linhas.add(linha);
        }
        return linhas;
    }

    /* =====================================================================
     * Relatório 1 – Vendas por Região (Bairro) últimos 3 meses
     * ===================================================================== */

    public void relatorio1VendasPorRegiao(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_VENDAS_POR_REGIAO,
                        dataInicial, dataFinal);
        List<String> colunas = List.of("regiao", "qtd_pedidos", "faturamento", "ticket_medio", "ultimo_pedido");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double faturamentoTotal = dados.stream()
                .mapToDouble(m -> m.get("faturamento") instanceof Number n ? n.doubleValue() : 0).sum();
        long totalPedidos = dados.stream()
                .mapToLong(m -> m.get("qtd_pedidos") instanceof Number n ? n.longValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(faturamentoTotal), "Faturamento total"),
                mapaKpi(numero(totalPedidos), "Total de pedidos"),
                mapaKpi(totalPedidos > 0 ? moeda(faturamentoTotal / totalPedidos) : "R$ 0,00", "Ticket médio"),
                mapaKpi(numero(dados.size()), "Regiões atendidas")
        );

        String titulo = "Vendas por Região (Bairro)";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_1_vendas_por_regiao", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_1_vendas_por_regiao", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 2 – Top 10 Produtos Mais Vendidos */

    public void relatorio2TopProdutos(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_TOP_PRODUTOS,
                        dataInicial, dataFinal);
        List<String> colunas = List.of("produto", "categoria", "quantidade_vendida", "receita", "qtd_pedidos");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double receitaTotal = dados.stream()
                .mapToDouble(m -> m.get("receita") instanceof Number n ? n.doubleValue() : 0).sum();
        long qtdTotal = dados.stream()
                .mapToLong(m -> m.get("quantidade_vendida") instanceof Number n ? n.longValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(receitaTotal), "Receita dos Top 10"),
                mapaKpi(numero(qtdTotal), "Itens vendidos"),
                mapaKpi(numero(dados.size()), "Produtos no ranking"),
                mapaKpi(dados.isEmpty() ? "-" : texto(dados.get(0).get("produto")), "Produto líder")
        );

        String titulo = "Top 10 Produtos Mais Vendidos";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_2_top_produtos", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_2_top_produtos", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 3 – Faturamento Mensal e Lucro Bruto (últimos 12 meses) */

    public void relatorio3FaturamentoMensal(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_FATURAMENTO_MENSAL,
                        dataInicial, dataFinal);
        List<String> colunas = List.of("mes", "qtd_pedidos", "receita", "custo", "lucro_bruto", "margem_percentual");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double receita = dados.stream()
                .mapToDouble(m -> m.get("receita") instanceof Number n ? n.doubleValue() : 0).sum();
        double custo = dados.stream()
                .mapToDouble(m -> m.get("custo") instanceof Number n ? n.doubleValue() : 0).sum();
        double lucro = receita - custo;

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(receita), "Receita total"),
                mapaKpi(moeda(custo), "Custo total"),
                mapaKpi(moeda(lucro), "Lucro bruto"),
                mapaKpi(receita > 0 ? String.format(PT_BR, "%.2f%%", 100 * lucro / receita) : "0,00%", "Margem média")
        );

        String titulo = "Faturamento Mensal e Lucro Bruto";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_3_faturamento_mensal", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_3_faturamento_mensal", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 4 – Estoque Crítico (abaixo do mínimo) */

    public void relatorio4EstoqueCritico() throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_ESTOQUE_CRITICO);
        List<String> colunas = List.of("ingrediente", "unidade", "estoque_atual", "estoque_minimo",
                "custo_unitario", "investimento_reposicao", "zerado");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double investimento = dados.stream()
                .mapToDouble(m -> m.get("investimento_reposicao") instanceof Number n ? n.doubleValue() : 0).sum();
        long zerados = dados.stream()
                .filter(m -> Boolean.TRUE.equals(m.get("zerado"))).count();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(numero(dados.size()), "Itens abaixo do mínimo"),
                mapaKpi(numero(zerados), "Itens zerados"),
                mapaKpi(moeda(investimento), "Investimento p/ reposição"),
                mapaKpi("-", "Última atualização")
        );

        String titulo = "Estoque Crítico – Ingredientes Abaixo do Mínimo";
        String subtitulo = "Tudiminas Delivery | Estoque de ingredientes";

        gerarPDF("relatorio_4_estoque_critico", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_4_estoque_critico", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 5 – Compras por Fornecedor */

    public void relatorio5ComprasPorFornecedor(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_COMPRAS_FORNECEDOR,
                        dataInicial, dataFinal);
        List<String> colunas = List.of("fornecedor", "cnpj", "qtd_compras", "total_comprado", "ultima_compra", "notas_fiscais");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double total = dados.stream()
                .mapToDouble(m -> m.get("total_comprado") instanceof Number n ? n.doubleValue() : 0).sum();
        long compras = dados.stream()
                .mapToLong(m -> m.get("qtd_compras") instanceof Number n ? n.longValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(total), "Total comprado"),
                mapaKpi(numero(compras), "Pedidos de compra"),
                mapaKpi(numero(dados.size()), "Fornecedores"),
                mapaKpi(dados.isEmpty() ? "-" : texto(dados.get(0).get("fornecedor")), "Maior fornecedor")
        );

        String titulo = "Compras por Fornecedor";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_5_compras_por_fornecedor", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_5_compras_por_fornecedor", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 6 – Pedidos por Status (operacional) */

    public void relatorio6PedidosPorStatus(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_PEDIDOS_STATUS,
                        dataInicial, dataFinal, dataInicial, dataFinal);
        List<String> colunas = List.of("status", "qtd_pedidos", "faturamento", "percentual");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        long totalPedidos = dados.stream()
                .mapToLong(m -> m.get("qtd_pedidos") instanceof Number n ? n.longValue() : 0).sum();
        double faturamento = dados.stream()
                .mapToDouble(m -> m.get("faturamento") instanceof Number n ? n.doubleValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(numero(totalPedidos), "Total de pedidos"),
                mapaKpi(moeda(faturamento), "Faturamento"),
                mapaKpi(numero(dados.size()), "Status distintos"),
                mapaKpi("-", "Período analisado")
        );

        String titulo = "Pedidos por Status (Operacional)";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_6_pedidos_por_status", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_6_pedidos_por_status", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 7 – RH: Folha de pagamento por cargo */

    public void relatorio7RHFolha() throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_RH_FOLHA);
        List<String> colunas = List.of("cargo", "status", "qtd_funcionarios", "salario_medio",
                "folha_por_cargo", "salario_min", "salario_max");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double folhaTotal = dados.stream()
                .mapToDouble(m -> m.get("folha_por_cargo") instanceof Number n ? n.doubleValue() : 0).sum();
        long funcionarios = dados.stream()
                .mapToLong(m -> m.get("qtd_funcionarios") instanceof Number n ? n.longValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(folhaTotal), "Folha total (mês)"),
                mapaKpi(numero(funcionarios), "Funcionários"),
                mapaKpi(funcionarios > 0 ? moeda(folhaTotal / funcionarios) : "R$ 0,00", "Média por funcionário"),
                mapaKpi(numero(dados.size()), "Cargos mapeados")
        );

        String titulo = "RH – Folha de Pagamento e Custos por Cargo";
        String subtitulo = "Tudiminas Delivery | Gestão de pessoas";

        gerarPDF("relatorio_7_rh_folha", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_7_rh_folha", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 8 – Fluxo de Caixa por tipo e mês */

    public void relatorio8FluxoCaixa(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_FLUXO_CAIXA,
                        dataInicial, dataFinal);
        List<String> colunas = List.of("mes", "tipo", "qtd_lancamentos", "total");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double entradas = dados.stream()
                .filter(m -> "Entrada".equalsIgnoreCase(texto(m.get("tipo"))))
                .mapToDouble(m -> m.get("total") instanceof Number n ? n.doubleValue() : 0).sum();
        double saidas = dados.stream()
                .filter(m -> "Saída".equalsIgnoreCase(texto(m.get("tipo"))))
                .mapToDouble(m -> m.get("total") instanceof Number n ? n.doubleValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(entradas), "Entradas"),
                mapaKpi(moeda(saidas), "Saídas"),
                mapaKpi(moeda(entradas - saidas), "Saldo do período"),
                mapaKpi(numero(dados.size()), "Lançamentos")
        );

        String titulo = "Fluxo de Caixa por Tipo e Mês";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_8_fluxo_caixa", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_8_fluxo_caixa", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 9 – Forma de Pagamento */

    public void relatorio9FormaPagamento(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_FORMA_PAGAMENTO,
                        dataInicial, dataFinal, dataInicial, dataFinal);
        List<String> colunas = List.of("forma_pagamento", "qtd_pedidos", "faturamento", "ticket_medio", "participacao_percentual");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double faturamento = dados.stream()
                .mapToDouble(m -> m.get("faturamento") instanceof Number n ? n.doubleValue() : 0).sum();
        long pedidos = dados.stream()
                .mapToLong(m -> m.get("qtd_pedidos") instanceof Number n ? n.longValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(faturamento), "Faturamento total"),
                mapaKpi(numero(pedidos), "Total de pedidos"),
                mapaKpi(numero(dados.size()), "Formas de pagamento"),
                mapaKpi(pedidos > 0 ? moeda(faturamento / pedidos) : "R$ 0,00", "Ticket médio geral")
        );

        String titulo = "Faturamento por Forma de Pagamento";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_9_forma_pagamento", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_9_forma_pagamento", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* Relatório 10 – Clientes Mais Frequentes (fidelidade) */

    public void relatorio10ClientesFieis(String dataInicial, String dataFinal) throws Exception {
        List<Map<String, Object>> dados =
                RepositorioRelatorios.consultar(RepositorioRelatorios.SQL_CLIENTES_FIEIS,
                        dataInicial, dataFinal);
        List<String> colunas = List.of("cliente", "bairro", "qtd_pedidos", "total_gasto", "ticket_medio", "ultimo_pedido");
        List<List<String>> linhas = montarLinhas(dados, colunas);

        double totalGasto = dados.stream()
                .mapToDouble(m -> m.get("total_gasto") instanceof Number n ? n.doubleValue() : 0).sum();
        long pedidos = dados.stream()
                .mapToLong(m -> m.get("qtd_pedidos") instanceof Number n ? n.longValue() : 0).sum();

        List<Map<String, String>> kpis = List.of(
                mapaKpi(moeda(totalGasto), "Gasto dos Top 10"),
                mapaKpi(numero(pedidos), "Pedidos dos Top 10"),
                mapaKpi(numero(dados.size()), "Clientes no ranking"),
                mapaKpi(dados.isEmpty() ? "-" : texto(dados.get(0).get("cliente")), "Cliente topo")
        );

        String titulo = "Clientes Mais Frequentes (Fidelidade)";
        String subtitulo = "Período: " + data(dataInicial) + " a " + data(dataFinal)
                + " | Tudiminas Delivery";

        gerarPDF("relatorio_10_clientes_fieis", titulo, subtitulo, kpis, colunas, linhas);
        gerarExcel("relatorio_10_clientes_fieis", titulo, subtitulo, kpis, colunas, linhas);
    }

    /* =====================================================================
     * Servir relatórios programáticos direto na resposta HTTP
     * ===================================================================== */

    /**
     * Gera o relatório de índice <code>idx</code> em PDF e escreve o conteúdo
     * diretamente na <code>HttpServletResponse</code>.
     *
     * @param idx      índice do relatório (1 a 10)
     * @param response resposta HTTP para onde o PDF será escrito
     * @throws Exception se houver erro ao gerar ou enviar o relatório
     */
    public void gerarPdf(int idx, HttpServletResponse response) throws Exception {
        gerarRelatorioProgramatico(idx, "pdf", response);
    }

    /**
     * Gera o relatório de índice <code>idx</code> em Excel (.xlsx) e escreve o
     * conteúdo diretamente na <code>HttpServletResponse</code>.
     *
     * @param idx      índice do relatório (1 a 10)
     * @param response resposta HTTP para onde o Excel será escrito
     * @throws Exception se houver erro ao gerar ou enviar o relatório
     */
    public void gerarExcel(int idx, HttpServletResponse response) throws Exception {
        gerarRelatorioProgramatico(idx, "xlsx", response);
    }

    private void gerarRelatorioProgramatico(int idx, String formato, HttpServletResponse response)
            throws Exception {
        String dataInicial = "2024-01-01";
        String dataFinal = "2024-12-31";

        String nomeBase;
        switch (idx) {
            case 1:
                relatorio1VendasPorRegiao(dataInicial, dataFinal);
                nomeBase = "relatorio_1_vendas_por_regiao";
                break;
            case 2:
                relatorio2TopProdutos(dataInicial, dataFinal);
                nomeBase = "relatorio_2_top_produtos";
                break;
            case 3:
                relatorio3FaturamentoMensal(dataInicial, dataFinal);
                nomeBase = "relatorio_3_faturamento_mensal";
                break;
            case 4:
                relatorio4EstoqueCritico();
                nomeBase = "relatorio_4_estoque_critico";
                break;
            case 5:
                relatorio5ComprasPorFornecedor(dataInicial, dataFinal);
                nomeBase = "relatorio_5_compras_por_fornecedor";
                break;
            case 6:
                relatorio6PedidosPorStatus(dataInicial, dataFinal);
                nomeBase = "relatorio_6_pedidos_por_status";
                break;
            case 7:
                relatorio7RHFolha();
                nomeBase = "relatorio_7_rh_folha";
                break;
            case 8:
                relatorio8FluxoCaixa(dataInicial, dataFinal);
                nomeBase = "relatorio_8_fluxo_caixa";
                break;
            case 9:
                relatorio9FormaPagamento(dataInicial, dataFinal);
                nomeBase = "relatorio_9_forma_pagamento";
                break;
            case 10:
                relatorio10ClientesFieis(dataInicial, dataFinal);
                nomeBase = "relatorio_10_clientes_fieis";
                break;
            default:
                throw new IllegalArgumentException("Relatório inválido: " + idx);
        }

        String extensao = "pdf".equalsIgnoreCase(formato) ? ".pdf" : ".xlsx";
        Path arquivo = SAIDA_DIR.resolve(nomeBase + extensao);
        if (!Files.isReadable(arquivo)) {
            throw new IOException("Arquivo de relatório não gerado: " + arquivo);
        }

        String contentType = "pdf".equalsIgnoreCase(formato)
                ? "application/pdf"
                : "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
        response.setContentType(contentType);
        response.setHeader("Content-Disposition", "attachment; filename=\"" + nomeBase + extensao + "\"");

        try (InputStream in = new BufferedInputStream(Files.newInputStream(arquivo));
             OutputStream out = response.getOutputStream()) {
            in.transferTo(out);
        }
    }

    /* =====================================================================
     * Helpers internos
     * ===================================================================== */

    private static Map<String, String> mapaKpi(String valor, String rotulo) {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("valor", valor);
        m.put("rotulo", rotulo);
        return m;
    }
}
