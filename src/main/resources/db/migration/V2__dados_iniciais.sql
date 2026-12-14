INSERT INTO categoria(nome)
VALUES ('Livros'), ('Eletrônicos'), ('Casa'), ('Esporte'), ('Papelaria');

INSERT INTO produto (nome, descricao, preco, estoque, ativo, categoria_id)
SELECT 'Produto ' || n,
       'Descrição do produto ' || n,
       10 + (n * 7.35) % 490,
        n % 30,
        TRUE,
        (n % 5) + 1
FROM generate_series(1, 50) AS n;

INSERT INTO cliente(nome, email)
SELECT 'Cliente ' || n, 'cliente' || n || '@loja.dev'
FROM generate_series(1, 10) AS n;

INSERT INTO item_pedido(pedido_id, produto_id, quantidade, preco_unitario)
SELECT p.id, pr.id, 1 + (p.id + pr.id) % 3, pr.preco
FROM pedido p
JOIN produto pr ON(pr.id + p.id * 7) % 17 = 0;

