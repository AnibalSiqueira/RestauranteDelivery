/*
-- The file doesn't run if uncommented --
CREATE DATABASE if NOT EXISTS delivery
CHARACTER SET UTF8MB4
COLLATE UTF8MB4_UNICODE_CI;
*/

CREATE TABLE if NOT EXISTS tb_fornecedores (
	id_fornecedor INT NOT NULL AUTO_INCREMENT,
	cnpj_fornecedor VARCHAR(18) NOT NULL,
	razao_social_fornecedor VARCHAR(200) NOT NULL,
	nome_fantasia_fornecedor VARCHAR(200) NOT NULL,
	endereco_fornecedor VARCHAR(200) NOT NULL,
	telefone_fornecedor VARCHAR(13) NOT NULL,
	email_fornecedor VARCHAR(100) NOT NULL,
	ativo TINYINT(1) DEFAULT 1,
	PRIMARY KEY (id_fornecedor)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_ingredientes (
	id_ingrediente INT NOT NULL AUTO_INCREMENT,
   nome_ingrediente VARCHAR(200) NOT NULL,
	unidade_medida VARCHAR(20) NOT NULL,
   estoque_atual DECIMAL(10,3) NOT NULL DEFAULT 0,
   estoque_minimo DECIMAL(10,3) NOT NULL DEFAULT 0,
   custo_unitario DECIMAL(10,2) NOT NULL DEFAULT 0,
   PRIMARY KEY (id_ingrediente)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_semi_produtos (
	id_semi_produto INT NOT NULL AUTO_INCREMENT,
   nome_semi_produto VARCHAR(200) NOT NULL,
	descricao_semi_produto TEXT,
   unidade_medida VARCHAR(20) NOT NULL,
   estoque_atual DECIMAL(10,3) NOT NULL DEFAULT 0,
   custo_producao DECIMAL(10,2) NOT NULL DEFAULT 0,
   PRIMARY KEY (id_semi_produto)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_produtos(
	id_produto INT NOT NULL AUTO_INCREMENT,
   nome_produto VARCHAR(200) NOT NULL,
   descricao_produto TEXT,
   categoria_produto VARCHAR(100) NOT NULL,
   preco_venda DECIMAL(10,2) NOT NULL,
   custo_produto DECIMAL(10,2) NOT NULL DEFAULT 0,
	disponivel TINYINT(1) NOT NULL DEFAULT 1,
   PRIMARY KEY (id_produto)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_receitas(
	id_receita INT NOT NULL AUTO_INCREMENT,
   id_produto INT,
   id_semi_produto INT,
   descricao_receita TEXT,
   porcoes INT NOT NULL DEFAULT 1,
   PRIMARY KEY (id_receita),
   FOREIGN KEY (id_produto) REFERENCES tb_produtos(id_produto),
   FOREIGN KEY (id_semi_produto) REFERENCES tb_semi_produtos(id_semi_produto)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_receitas_ingredientes(
	id_receita_ingrediente INT NOT NULL AUTO_INCREMENT,
   id_receita INT NOT NULL,
   id_ingrediente INT,
   id_semi_produto INT,
   quantidade DECIMAL(10,3) NOT NULL,
   unidade_medida VARCHAR(20) NOT NULL,
   PRIMARY KEY (id_receita_ingrediente),
   FOREIGN KEY (id_receita) REFERENCES tb_receitas(id_receita),
   FOREIGN KEY (id_ingrediente) REFERENCES tb_ingredientes(id_ingrediente),
   FOREIGN KEY (id_semi_produto) REFERENCES tb_semi_produtos(id_semi_produto)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_compras(
	id_compra INT NOT NULL AUTO_INCREMENT,
   id_fornecedor INT NOT NULL,
   data_compra DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   valor_total DECIMAL(10,2) NOT NULL DEFAULT 0,
   numero_nota_fiscal VARCHAR(50),
   status_compra VARCHAR(50) NOT NULL DEFAULT 'pendente',
	PRIMARY KEY (id_compra),
   FOREIGN KEY (id_fornecedor) REFERENCES tb_fornecedores(id_fornecedor)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_itens_compra(
	id_item_compra INT NOT NULL AUTO_INCREMENT,
   id_compra INT NOT NULL,
   id_ingrediente INT NOT NULL,
   quantidade DECIMAL(10,3) NOT NULL,
   unidade_medida VARCHAR(20) NOT NULL,
   preco_unitario DECIMAL(10,2) NOT NULL,
   PRIMARY KEY (id_item_compra),
   FOREIGN KEY (id_compra) REFERENCES tb_compras(id_compra),
   FOREIGN KEY (id_ingrediente) REFERENCES tb_ingredientes(id_ingrediente)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_pedidos(
	id_pedido INT NOT NULL AUTO_INCREMENT,
   data_hora_pedido DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   nome_cliente VARCHAR(200) NOT NULL,
   telefone_cliente VARCHAR(13) NOT NULL,
   endereco_entrega VARCHAR(300) NOT NULL,
   status_pedido VARCHAR(50) NOT NULL DEFAULT 'recebido',
   valor_total DECIMAL(10,2) NOT NULL DEFAULT 0,
   forma_pagamento VARCHAR(50) NOT NULL,
   observacao TEXT,
   PRIMARY KEY (id_pedido)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_itens_pedido(
	id_item_pedido INT NOT NULL AUTO_INCREMENT,
   id_pedido INT NOT NULL,
   id_produto INT NOT NULL,
   quantidade INT NOT NULL DEFAULT 1,
   preco_unitario DECIMAL(10,2) NOT NULL,
   observacao VARCHAR(300),
   PRIMARY KEY (id_item_pedido),
   FOREIGN KEY (id_pedido) REFERENCES tb_pedidos(id_pedido),
   FOREIGN KEY (id_produto) REFERENCES tb_produtos(id_produto)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_transacoes_comerciais(
    id_transacao INT NOT NULL AUTO_INCREMENT,
    tipo_transacao VARCHAR(20) NOT NULL,
    id_parte_relacionada INT,
    data_transacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    valor_total DECIMAL(10,2) NOT NULL DEFAULT 0,
    numero_documento VARCHAR(50),
    status_transacao VARCHAR(50) NOT NULL DEFAULT 'pendente',
    forma_pagamento VARCHAR(50),
    observacao TEXT,
    PRIMARY KEY (id_transacao)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_itens_transacao(
    id_item_transacao INT NOT NULL AUTO_INCREMENT,
    id_transacao INT NOT NULL,
    id_produto_ingrediente INT NOT NULL,
    tipo_item VARCHAR(20) NOT NULL,
    quantidade DECIMAL(10,3) NOT NULL,
    unidade_medida VARCHAR(20) NOT NULL,
    preco_unitario DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (id_item_transacao),
    FOREIGN KEY (id_transacao) REFERENCES tb_transacoes_comerciais(id_transacao)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_log(
	id_log INT NOT NULL AUTO_INCREMENT,
   data_hora_log DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   tabela_afetada VARCHAR(100) NOT NULL,
   operacao VARCHAR(20) NOT NULL,
   descricao_log TEXT,
   usuario_log VARCHAR(100),
   PRIMARY KEY (id_log)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_movimentacao_financeira(
	id_movimentacao INT NOT NULL AUTO_INCREMENT,
   data_hora_movimentacao DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   tipo_movimentacao VARCHAR(20) NOT NULL,
   valor DECIMAL(10,2) NOT NULL,
   descricao VARCHAR(300),
   id_transacao INT,
   forma_pagamento VARCHAR(50),
   PRIMARY KEY (id_movimentacao),
   FOREIGN KEY (id_transacao) REFERENCES tb_transacoes_comerciais(id_transacao)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_usuarios(
	id_usuario INT NOT NULL AUTO_INCREMENT,
   nome_usuario VARCHAR(200) NOT NULL,
   email_usuario VARCHAR(200) NOT NULL UNIQUE,
   senha_hash VARCHAR(255) NOT NULL,
   papel VARCHAR(20) NOT NULL DEFAULT 'CLIENTE',
   ativo TINYINT(1) NOT NULL DEFAULT 1,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   PRIMARY KEY (id_usuario)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;

CREATE TABLE if NOT EXISTS tb_password_reset_tokens(
	id_token INT NOT NULL AUTO_INCREMENT,
   id_usuario INT NOT NULL,
   token VARCHAR(255) NOT NULL UNIQUE,
   expiracao DATETIME NOT NULL,
   usado TINYINT(1) NOT NULL DEFAULT 0,
   PRIMARY KEY (id_token),
   FOREIGN KEY (id_usuario) REFERENCES tb_usuarios(id_usuario)
) ENGINE = INNODB CHARACTER SET UTF8MB4 COLLATE UTF8MB4_UNICODE_CI;
