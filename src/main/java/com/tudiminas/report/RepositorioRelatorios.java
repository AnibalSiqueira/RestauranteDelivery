package com.tudiminas.report;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Repositório de consultas dos relatórios gerenciais do Restaurante Delivery.
 *
 * <p>Todas as consultas abaixo são parametrizadas por {@code ?} para data inicial
 * e/ou data final quando aplicável. Elas podem ser consumidas:</p>
 * <ul>
 *   <li>pela Abordagem 1 (JasperReports) — passando o {@link Connection} e a
 *   query direta no JRXML;</li>
 *   <li>pela Abordagem 3 (programática) — executando via JDBC e transformando
 *   o {@link ResultSet} em {@link List}&lt;{@link Map}&gt;.</li>
 * </ul>
 */
public final class RepositorioRelatorios {

    private RepositorioRelatorios() {
        // classe de utilitário, não instanciada
    }

    /* =====================================================================
     * PARÂMETROS COMUNS (utilizados nos JRXML e nas consultas programáticas)
     * ===================================================================== */
    /** Data/hora inicial do filtro (inclusive). Formato esperado: yyyy-MM-dd HH:mm:ss */
    public static final String PARAM_DATA_INICIAL = "dataInicial";
    /** Data/hora final do filtro (inclusive). Formato esperado: yyyy-MM-dd HH:mm:ss */
    public static final String PARAM_DATA_FINAL = "dataFinal";

    /* =====================================================================
     * RELATÓRIO 1 – Vendas por Região (Bairro) nos últimos 3 meses
     * ===================================================================== */
    public static final String SQL_VENDAS_POR_REGIAO = """
        SELECT c.bairro                                        AS regiao,
               COUNT(p.id_pedido)                              AS qtd_pedidos,
               COALESCE(SUM(p.valor_total), 0)                 AS faturamento,
               COALESCE(AVG(p.valor_total), 0)                 AS ticket_medio,
               MAX(p.data_hora_pedido)                         AS ultimo_pedido
        FROM   tb_pedidos p
        JOIN   tb_clientes c ON c.id_cliente = p.id_cliente
        WHERE  p.data_hora_pedido BETWEEN ? AND ?
        GROUP  BY c.bairro
        ORDER  BY faturamento DESC
        """;

    /* =====================================================================
     * RELATÓRIO 2 – Top 10 Produtos Mais Vendidos (quantidade e receita)
     * ===================================================================== */
    public static final String SQL_TOP_PRODUTOS = """
        SELECT pr.nome_produto            AS produto,
               pr.categoria_produto       AS categoria,
               SUM(ip.quantidade)         AS quantidade_vendida,
               COALESCE(SUM(ip.quantidade * ip.preco_unitario), 0) AS receita,
               COUNT(DISTINCT ip.id_pedido) AS qtd_pedidos
        FROM   tb_itens_pedido ip
        JOIN   tb_produtos pr ON pr.id_produto = ip.id_produto
        JOIN   tb_pedidos p   ON p.id_pedido = ip.id_pedido
        WHERE  p.data_hora_pedido BETWEEN ? AND ?
        GROUP  BY pr.id_produto, pr.nome_produto, pr.categoria_produto
        ORDER  BY quantidade_vendida DESC
        LIMIT  10
        """;

    /* =====================================================================
     * RELATÓRIO 3 – Faturamento Mensal e Lucro Bruto (últimos 12 meses)
     * ===================================================================== */
    public static final String SQL_FATURAMENTO_MENSAL = """
        SELECT DATE_FORMAT(p.data_hora_pedido, '%Y-%m')      AS mes,
               COUNT(DISTINCT p.id_pedido)                   AS qtd_pedidos,
               COALESCE(SUM(p.valor_total), 0)               AS receita,
               COALESCE(SUM(ip.quantidade * pr.custo_produto), 0) AS custo,
               COALESCE(SUM(p.valor_total) - SUM(ip.quantidade * pr.custo_produto), 0) AS lucro_bruto,
               CASE WHEN SUM(p.valor_total) > 0
                    THEN ROUND(100 * (SUM(p.valor_total) - SUM(ip.quantidade * pr.custo_produto))
                                 / SUM(p.valor_total), 2)
                    ELSE 0 END                               AS margem_percentual
        FROM   tb_pedidos p
        JOIN   tb_itens_pedido ip ON ip.id_pedido = p.id_pedido
        JOIN   tb_produtos pr     ON pr.id_produto = ip.id_produto
        WHERE  p.data_hora_pedido BETWEEN ? AND ?
        GROUP  BY mes
        ORDER  BY mes
        """;

    /* =====================================================================
     * RELATÓRIO 4 – Estoque Crítico (abaixo do estoque mínimo)
     * ===================================================================== */
    public static final String SQL_ESTOQUE_CRITICO = """
        SELECT i.id_ingrediente          AS id,
               i.nome_ingrediente        AS ingrediente,
               i.unidade_medida          AS unidade,
               i.estoque_atual           AS estoque_atual,
               i.estoque_minimo          AS estoque_minimo,
               i.custo_unitario          AS custo_unitario,
               ROUND(i.custo_unitario * GREATEST(i.estoque_minimo - i.estoque_atual, 0), 2) AS investimento_reposicao,
               (i.estoque_atual <= 0)    AS zerado
        FROM   tb_ingredientes i
        WHERE  i.estoque_atual < i.estoque_minimo
        ORDER  BY investimento_reposicao DESC
        """;

    /* =====================================================================
     * RELATÓRIO 5 – Compras por Fornecedor
     * ===================================================================== */
    public static final String SQL_COMPRAS_FORNECEDOR = """
        SELECT f.id_fornecedor           AS id,
               f.nome_fantasia_fornecedor AS fornecedor,
               f.cnpj_fornecedor          AS cnpj,
               COUNT(c.id_compra)         AS qtd_compras,
               COALESCE(SUM(c.valor_total), 0) AS total_comprado,
               MAX(c.data_compra)         AS ultima_compra,
               GROUP_CONCAT(DISTINCT c.numero_nota_fiscal SEPARATOR ', ') AS notas_fiscais
        FROM   tb_compras c
        JOIN   tb_fornecedores f ON f.id_fornecedor = c.id_fornecedor
        WHERE  c.data_compra BETWEEN ? AND ?
        GROUP  BY f.id_fornecedor, f.nome_fantasia_fornecedor, f.cnpj_fornecedor
        ORDER  BY total_comprado DESC
        """;

    /* =====================================================================
     * RELATÓRIO 6 – Pedidos por Status (operacional)
     * ===================================================================== */
    public static final String SQL_PEDIDOS_STATUS = """
        SELECT p.status_pedido           AS status,
               COUNT(*)                  AS qtd_pedidos,
               COALESCE(SUM(p.valor_total), 0) AS faturamento,
               ROUND(100 * COUNT(*) / (SELECT COUNT(*) FROM tb_pedidos
                                       WHERE data_hora_pedido BETWEEN ? AND ?), 2) AS percentual
        FROM   tb_pedidos p
        WHERE  p.data_hora_pedido BETWEEN ? AND ?
        GROUP  BY p.status_pedido
        ORDER  BY qtd_pedidos DESC
        """;

    /* =====================================================================
     * RELATÓRIO 7 – RH: Folha de pagamento e custos por cargo
     * ===================================================================== */
    public static final String SQL_RH_FOLHA = """
        SELECT f.titulo_funcionario      AS cargo,
               f.status_funcionario      AS status,
               COUNT(*)                  AS qtd_funcionarios,
               ROUND(AVG(f.salario_funcionario), 2) AS salario_medio,
               ROUND(SUM(f.salario_funcionario), 2) AS folha_por_cargo,
               MIN(f.salario_funcionario) AS salario_min,
               MAX(f.salario_funcionario) AS salario_max
        FROM   tb_funcionarios f
        GROUP  BY f.titulo_funcionario, f.status_funcionario
        ORDER  BY folha_por_cargo DESC
        """;

    /* =====================================================================
     * RELATÓRIO 8 – Fluxo de Caixa por tipo e mês
     * ===================================================================== */
    public static final String SQL_FLUXO_CAIXA = """
        SELECT DATE_FORMAT(data_hora_movimentacao, '%Y-%m') AS mes,
               tipo_movimentacao                            AS tipo,
               COUNT(*)                                     AS qtd_lancamentos,
               ROUND(SUM(valor), 2)                         AS total
        FROM   tb_movimentacao_financeira
        WHERE  data_hora_movimentacao BETWEEN ? AND ?
        GROUP  BY mes, tipo
        ORDER  BY mes, tipo
        """;

    /* =====================================================================
     * RELATÓRIO 9 – Forma de Pagamento (faturamento e ticket médio)
     * ===================================================================== */
    public static final String SQL_FORMA_PAGAMENTO = """
        SELECT p.forma_pagamento         AS forma_pagamento,
               COUNT(*)                  AS qtd_pedidos,
               COALESCE(SUM(p.valor_total), 0) AS faturamento,
               ROUND(AVG(p.valor_total), 2)   AS ticket_medio,
               ROUND(100 * SUM(p.valor_total) /
                     (SELECT SUM(valor_total) FROM tb_pedidos
                      WHERE data_hora_pedido BETWEEN ? AND ?), 2) AS participacao_percentual
        FROM   tb_pedidos p
        WHERE  p.data_hora_pedido BETWEEN ? AND ?
        GROUP  BY p.forma_pagamento
        ORDER  BY faturamento DESC
        """;

    /* =====================================================================
     * RELATÓRIO 10 – Clientes Mais Frequentes (fidelidade)
     * ===================================================================== */
    public static final String SQL_CLIENTES_FIEIS = """
        SELECT c.id_cliente              AS id,
               c.nome_cliente            AS cliente,
               c.bairro                  AS bairro,
               COUNT(p.id_pedido)        AS qtd_pedidos,
               COALESCE(SUM(p.valor_total), 0) AS total_gasto,
               ROUND(AVG(p.valor_total), 2) AS ticket_medio,
               MAX(p.data_hora_pedido)   AS ultimo_pedido
        FROM   tb_clientes c
        JOIN   tb_pedidos p ON p.id_cliente = c.id_cliente
        WHERE  p.data_hora_pedido BETWEEN ? AND ?
        GROUP  BY c.id_cliente, c.nome_cliente, c.bairro
        ORDER  BY total_gasto DESC
        LIMIT  10
        """;

    /* ------------------------------------------------------------------ */
    /** Todas as consultas indexadas por nome de relatório. */
    public static final Map<String, String> QUERIES;

    static {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("relatorio_1_vendas_por_regiao", SQL_VENDAS_POR_REGIAO);
        m.put("relatorio_2_top_produtos", SQL_TOP_PRODUTOS);
        m.put("relatorio_3_faturamento_mensal", SQL_FATURAMENTO_MENSAL);
        m.put("relatorio_4_estoque_critico", SQL_ESTOQUE_CRITICO);
        m.put("relatorio_5_compras_fornecedor", SQL_COMPRAS_FORNECEDOR);
        m.put("relatorio_6_pedidos_por_status", SQL_PEDIDOS_STATUS);
        m.put("relatorio_7_rh_folha", SQL_RH_FOLHA);
        m.put("relatorio_8_fluxo_caixa", SQL_FLUXO_CAIXA);
        m.put("relatorio_9_forma_pagamento", SQL_FORMA_PAGAMENTO);
        m.put("relatorio_10_clientes_fieis", SQL_CLIENTES_FIEIS);
        QUERIES = Map.copyOf(m);
    }

    /**
     * Executa uma consulta parametrizada e retorna as linhas como
     * lista de mapas (coluna -> valor). Ideal para a Abordagem 3.
     *
     * @param sql    consulta SQL com parâmetros {@code ?}
     * @param params valores dos parâmetros, em ordem
     * @return lista de mapas representando cada linha
     * @throws SQLException em caso de falha de acesso a dados
     */
    public static List<Map<String, Object>> consultar(String sql, Object... params) throws SQLException {
        List<Map<String, Object>> linhas = new ArrayList<>();
        try (Connection con = ConexaoRelatorio.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData md = rs.getMetaData();
                int colunas = md.getColumnCount();
                while (rs.next()) {
                    Map<String, Object> linha = new LinkedHashMap<>();
                    for (int i = 1; i <= colunas; i++) {
                        linha.put(md.getColumnLabel(i), rs.getObject(i));
                    }
                    linhas.add(linha);
                }
            }
        }
        return linhas;
    }

    public static Connection getConnection() throws SQLException {
        return ConexaoRelatorio.getConnection();
    }
}
