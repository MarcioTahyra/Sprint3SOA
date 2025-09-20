CREATE TABLE cliente (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    idade INT NOT NULL,
    liquidez_disponivel NUMERIC(15,2) NOT NULL,
    perfil VARCHAR(20) NOT NULL,
    objetivo VARCHAR(20) NOT NULL
);
