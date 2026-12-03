#Creates the database and allow for all characters
#CREATE DATABASE IF NOT EXISTS restaurante
#CHARACTER SET utf8mb4
#COLLATE utf8mb4_unicode_ci;

#Clients table, saving common information
CREATE TABLE IF NOT EXISTS tb_clientes (
	id_cliente INT NOT NULL AUTO_INCREMENT,
   nome_cliente VARCHAR(70) NOT NULL,
   telefone_cliente VARCHAR(13) NOT NULL,
   bairro_cliente VARCHAR(30) NOT NULL,
   rua_cliente VARCHAR(50) NOT NULL,
   numero_cliente VARCHAR(5) NOT NULL,
   complemento_cliente TEXT,
   aniversario_cliente DATE NOT NULL,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
   PRIMARY KEY (id_cliente)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Supplier table, saves legal info
CREATE TABLE if NOT EXISTS tb_fornecedores (
	id_fornecedor INT NOT NULL AUTO_INCREMENT,
	cnpj_fornecedor VARCHAR(18) NOT NULL,
	razao_social_fornecedor VARCHAR(200) NOT NULL,
	nome_fantasia_fornecedor VARCHAR(200) NOT NULL,
	endereco_fornecedor VARCHAR(200) NOT NULL,
	telefone_fornecedor VARCHAR(13) NOT NULL,
	email_fornecedor VARCHAR(100) NOT NULL,
	ativo TINYINT(1) DEFAULT 1,
	criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
	atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, 
	PRIMARY KEY (id_fornecedor)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Employee table, for legal reasons
CREATE TABLE IF NOT EXISTS tb_funcionarios (
	id_funcionario INT NOT NULL AUTO_INCREMENT,
   nome_funcionario VARCHAR(50) NOT NULL,
   email_funcionario VARCHAR(200) NOT NULL,
   telefone_funcionario VARCHAR(13) NOT NULL,
   titulo_funcionario VARCHAR(40) NOT NULL,
   salario_funcionario DECIMAL(10,2) NOT NULL,  
   data_contratacao DATE NOT NULL,
   data_termino DATE,
   status_funcionario ENUM("Ativo","Afastado","Férias","Demitido") DEFAULT "Ativo",  
   carteira_trabalho VARCHAR(12) NOT NULL,
   contato_emergencia VARCHAR(13) NOT NULL,
   observacoes TEXT,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
   PRIMARY KEY(id_funcionario)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;   

#Item table, saves items in categories based on what's bought and sold
CREATE TABLE IF NOT EXISTS tb_itens (
	id_item INT NOT NULL AUTO_INCREMENT,
   nome_item VARCHAR(40) NOT NULL,
   descricao_item TEXT NOT NULL,
   tipo_item VARCHAR(30) NOT NULL,
   unidade_medida VARCHAR(4) NOT NULL,
   estoque_atual DECIMAL(10,3) NOT NULL DEFAULT 0,
   estoque_minimo DECIMAL(10,3) NOT NULL DEFAULT 0,
   custo_unitario DECIMAL(10,2) NOT NULL DEFAULT 0,  
   preco_venda DECIMAL(10,2) NOT NULL DEFAULT 0,  
   disponivel TINYINT NOT NULL DEFAULT 1,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,  
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,  
   PRIMARY KEY(id_item)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Order table, one of the main functions, saves info about where to deliver
CREATE TABLE if NOT EXISTS tb_pedidos(
	id_pedido INT NOT NULL AUTO_INCREMENT,
   data_hora_pedido DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   id_cliente_id INT NOT NULL,
   status_pedido VARCHAR(50) NOT NULL DEFAULT 'em preparo',
   valor_total DECIMAL(10,2) NOT NULL DEFAULT 0,
   forma_pagamento VARCHAR(50) NOT NULL,
   observacao TEXT,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
   PRIMARY KEY (id_pedido),
   FOREIGN KEY (id_cliente_id) REFERENCES tb_clientes(id_cliente),
   INDEX idx_pedidos_cliente (id_cliente_id), 
   INDEX idx_pedidos_status (status_pedido), 
   INDEX idx_pedidos_data (data_hora_pedido)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Relation table for the orders
CREATE TABLE if NOT EXISTS tb_itens_pedido (
	id_itemPedido INT NOT NULL AUTO_INCREMENT,
   id_item_id INT NOT NULL,
   id_pedido_id INT NOT NULL,
   quantidade INT NOT NULL DEFAULT 1,
   observacao VARCHAR(300),
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,  
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,  
   PRIMARY KEY (id_itemPedido),
   FOREIGN KEY (id_item_id) REFERENCES tb_itens(id_item),
   FOREIGN KEY (id_pedido_id) REFERENCES tb_pedidos(id_pedido) ON DELETE CASCADE,
   INDEX idx_itens_pedido_item (id_item_id),
   INDEX idx_itens_pedido_pedido (id_pedido_id)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Buy table, info about what's been bought
CREATE TABLE if NOT EXISTS tb_compras(
	id_compra INT NOT NULL AUTO_INCREMENT,
   id_fornecedor_id INT NOT NULL,
   data_compra DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   valor_total DECIMAL(10,2) NOT NULL DEFAULT 0,
   numero_nota_fiscal VARCHAR(50) NOT null,
   status_compra VARCHAR(50) NOT NULL DEFAULT 'pendente',
	PRIMARY KEY (id_compra),
   FOREIGN KEY (id_fornecedor_id) REFERENCES tb_fornecedores(id_fornecedor),
   INDEX idx_compras_fornecedor (id_fornecedor_id),
   INDEX idx_compras_status (status_compra),
   INDEX idx_compras_data (data_compra)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Ralation talbe for the buy table
CREATE TABLE if NOT EXISTS tb_itens_compra(
	id_item_compra INT NOT NULL AUTO_INCREMENT,
   id_compra_id INT NOT NULL,
   id_item_id INT NOT NULL,
   quantidade DECIMAL(10,3) NOT NULL,
   unidade_medida VARCHAR(20) NOT NULL,
   preco_unitario DECIMAL(10,2) NOT NULL,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,  
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,  
   PRIMARY KEY (id_item_compra),
   FOREIGN KEY (id_compra_id) REFERENCES tb_compras(id_compra) ON DELETE CASCADE,  
   FOREIGN KEY (id_item_id) REFERENCES tb_itens(id_item),
   INDEX idx_itens_compra_compra (id_compra_id),
   INDEX idx_itens_compra_item (id_item_id)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Recipe table
CREATE TABLE IF NOT EXISTS tb_receitas (
	id_receita INT NOT NULL AUTO_INCREMENT,
   nome_receita VARCHAR(100) NOT NULL,
   descricao_receita TEXT NOT NULL,
   id_item_id INT NOT NULL,
   porcoes_receita DECIMAL(10,3) NOT NULL DEFAULT 0,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP, 
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP, 
   PRIMARY KEY(id_receita),
   FOREIGN KEY(id_item_id) REFERENCES tb_itens(id_item),
   INDEX idx_receitas_item (id_item_id)  
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Recipe ingredients junction table (many-to-many: receitas <-> itens as ingredients)
CREATE TABLE IF NOT EXISTS tb_ingredientes_receita (
	id_ingrediente_receita INT NOT NULL AUTO_INCREMENT,
   id_receita_id INT NOT NULL,
   id_item_id INT NOT NULL,  -- ingredient item from tb_itens
   quantidade DECIMAL(10,3) NOT NULL,
   unidade_medida VARCHAR(10) NOT NULL,
   ordem_preparo INT NOT NULL DEFAULT 0,
   criado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   atualizado_em DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
   PRIMARY KEY (id_ingrediente_receita),
   FOREIGN KEY (id_receita_id) REFERENCES tb_receitas(id_receita) ON DELETE CASCADE,
   FOREIGN KEY (id_item_id) REFERENCES tb_itens(id_item),
   INDEX idx_ingredientes_receita (id_receita_id),
   INDEX idx_ingredientes_item (id_item_id),
   UNIQUE KEY uk_receita_item (id_receita_id, id_item_id)  -- prevent duplicate ingredients per recipe
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

#Log table, saves info about the last edit made to the DB
CREATE TABLE if NOT EXISTS tb_log(
	id_log INT NOT NULL AUTO_INCREMENT,
   data_hora_log DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
   tabela_afetada VARCHAR(100) NOT NULL,
   operacao VARCHAR(20) NOT NULL,
   descricao_log TEXT,
   usuario_log VARCHAR(100),
   PRIMARY KEY (id_log),
   INDEX idx_log_tabela (tabela_afetada),
   INDEX idx_log_data (data_hora_log)
) engine = innodb CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
