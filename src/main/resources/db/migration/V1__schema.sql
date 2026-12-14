CREATE TABLE categoria (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE produto(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    descricao VARCHAR(2000),
    preco NUMERIC(10, 2) NOT NULL CHECK ( preco > 0 ),
    estoque INTEGER NOT NULL CHECK ( estoque > 0 ),
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    categoria_id BIGINT NOT NULL REFERENCES categoria(id),
    versao BIGINT NOT NULL DEFAULT 0
);
CREATE INDEX idx_produto_categoria ON produto(categoria_id);

CREATE TABLE cliente(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE
);

CREATE TABLE pedido(
    id BIGSERIAL PRIMARY KEY,
    client_id BIGINT NOT NULL REFERENCES cliente(id),
    status VARCHAR(20) NOT NULL,
    criado_em TIMESTAMP NOT NULL
);
CREATE INDEX idx_pedido_cliente ON pedido(client_id);

CREATE TABLE item_pedido(
    id BIGSERIAL PRIMARY KEY,
    pedido_id BIGINT NOT NULL REFERENCES pedido(id),
    produto_id BIGINT NOT NULL REFERENCES produto(id),
    quantidade INTEGER NOT NULL CHECK ( quantidade > 0 ),
    preco_unitario NUMERIC(10, 2) NOT NULL,
    UNIQUE (pedido_id, produto_id)
);
CREATE INDEX idx_item_produto ON item_pedido(produto_id);