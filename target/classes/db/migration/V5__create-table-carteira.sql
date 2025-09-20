CREATE TABLE carteira (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    explicacao TEXT,
    CONSTRAINT fk_cliente FOREIGN KEY (cliente_id) REFERENCES cliente (id)
);

-- tabela de relacionamento entre carteiras e ativos
CREATE TABLE carteira_ativo (
    carteira_id BIGINT NOT NULL,
    ativo_id BIGINT NOT NULL,
    PRIMARY KEY (carteira_id, ativo_id),
    CONSTRAINT fk_carteira FOREIGN KEY (carteira_id) REFERENCES carteira (id),
    CONSTRAINT fk_ativo FOREIGN KEY (ativo_id) REFERENCES ativo (id)
);
