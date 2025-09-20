-- ativo de Renda Fixa
INSERT INTO ativo (nome, descricao, risco, liquidez, classe) VALUES
('Tesouro Selic', 'Título público federal indexado à Selic', 1.0, 1000.00, 'RENDA_FIXA'),
('CDB Banco X', 'Certificado de Depósito Bancário', 1.5, 5000.00, 'RENDA_FIXA');

-- ativo de Renda Variável
INSERT INTO ativo (nome, descricao, risco, liquidez, classe) VALUES
('Ações PETR4', 'Ações da Petrobras', 7.0, 20000.00, 'RENDA_VARIAVEL'),
('Ações VALE3', 'Ações da Vale', 7.5, 15000.00, 'RENDA_VARIAVEL');

-- Fundos
INSERT INTO ativo (nome, descricao, risco, liquidez, classe) VALUES
('Fundo Multimercado XPTO', 'Fundo multimercado diversificado', 5.0, 10000.00, 'FUNDOS');

-- Criptoativo
INSERT INTO ativo (nome, descricao, risco, liquidez, classe) VALUES
('Bitcoin', 'Criptomoeda BTC', 9.0, 50000.00, 'CRIPTO');

-- Sustentáveis
INSERT INTO ativo (nome, descricao, risco, liquidez, classe) VALUES
('Fundo Verde Sustentável', 'Fundo de empresas ESG', 4.0, 8000.00, 'SUSTENTAVEL');

-- Commodities
INSERT INTO ativo (nome, descricao, risco, liquidez, classe) VALUES
('Ouro', 'Investimento em ouro físico', 6.0, 12000.00, 'COMMODITIES');
