-- Create tb_transacoes_comerciais table
CREATE TABLE IF NOT EXISTS tb_transacoes_comerciais (
    id_transacao INT AUTO_INCREMENT PRIMARY KEY,
    tipo_transacao VARCHAR(20) NOT NULL COMMENT 'compra ou venda',
    id_parte_relacionada INT NULL COMMENT 'id_fornecedor (compra) ou id_cliente (venda)',
    data_transacao DATETIME NOT NULL,
    valor_total DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    numero_documento VARCHAR(100) NOT NULL COMMENT 'nota fiscal (compra) ou numero pedido (venda)',
    status_transacao VARCHAR(30) NOT NULL,
    forma_pagamento VARCHAR(30) NOT NULL,
    observacao TEXT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    
    INDEX idx_tipo_transacao (tipo_transacao),
    INDEX idx_data_transacao (data_transacao),
    INDEX idx_status_transacao (status_transacao),
    INDEX idx_numero_documento (numero_documento)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create tb_itens_transacao table
CREATE TABLE IF NOT EXISTS tb_itens_transacao (
    id_item_transacao INT AUTO_INCREMENT PRIMARY KEY,
    id_transacao INT NOT NULL,
    id_produto_ingrediente INT NOT NULL COMMENT 'id_produto (tipo=produto) ou id_ingrediente (tipo=ingrediente)',
    tipo_item VARCHAR(20) NOT NULL COMMENT 'produto (venda) ou ingrediente (compra)',
    quantidade DECIMAL(10,3) NOT NULL DEFAULT 1.000,
    unidade_medida VARCHAR(20) NOT NULL DEFAULT 'UN',
    preco_unitario DECIMAL(10,2) NOT NULL DEFAULT 0.00,
    
    FOREIGN KEY (id_transacao) REFERENCES tb_transacoes_comerciais(id_transacao) ON DELETE CASCADE,
    INDEX idx_id_transacao (id_transacao),
    INDEX idx_tipo_item (tipo_item)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;