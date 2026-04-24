CREATE TABLE item_pedido (
    id BIGSERIAL PRIMARY KEY ,
    produto_id BIGINT NOT NULL ,
    quantidade INT NOT NULL ,
    preco NUMERIC(10,2) NOT NULL ,
    pedido_id BIGINT NOT NULL ,

    CONSTRAINT fk_item_pedido_produto
    FOREIGN KEY (produto_id)
    REFERENCES produto(id),

    CONSTRAINT fk_item_pedido_pedido
    FOREIGN KEY (pedido_id)
    REFERENCES pedido(id)
);