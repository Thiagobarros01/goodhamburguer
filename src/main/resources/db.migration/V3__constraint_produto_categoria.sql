ALTER TABLE produto
    ADD CONSTRAINT fk_produto_categoria
        FOREIGN KEY (categoria_id)
            REFERENCES categoria(id);