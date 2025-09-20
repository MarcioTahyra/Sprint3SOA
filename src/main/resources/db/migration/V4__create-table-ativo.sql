CREATE TABLE ativo (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    risco NUMERIC(5,2),
    liquidez NUMERIC(15,2),
    classe VARCHAR(30) NOT NULL
);
