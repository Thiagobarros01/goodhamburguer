CREATE TABLE pedido (
    id BIGSERIAL PRIMARY KEY ,
    valor_total NUMERIC(10,2) NOT NULL,
    cliente_id BIGINT NOT NULL,

    CONSTRAINT fk_pedido_cliente
    FOREIGN KEY (cliente_id)
    REFERENCES cliente(id)

);

