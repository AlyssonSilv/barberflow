-- V1__create_initial_tables.sql
-- Projeto: BarberFlow
-- Banco de Dados: MySQL

-- 1. Tabela de Usuários (Barbeiro/Admin)
CREATE TABLE usuarios (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL, 
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizado_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 2. Tabela de Clientes
CREATE TABLE clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(20) NOT NULL,
    foto_url VARCHAR(255),
    data_nascimento DATE,
    observacoes TEXT,
    ativo BOOLEAN NOT NULL DEFAULT TRUE, 
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizado_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 3. Tabela de Serviços
CREATE TABLE servicos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    preco_padrao DECIMAL(10, 2) NOT NULL,
    tempo_medio_minutos INT NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE, 
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizado_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- 4. Tabela de Agendamentos
CREATE TABLE agendamentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    servico_id BIGINT NOT NULL, 
    data_hora DATETIME NOT NULL,
    duracao_minutos INT NOT NULL,
    status ENUM('AGENDADO', 'CONFIRMADO', 'CONCLUIDO', 'CANCELADO', 'NAO_COMPARECEU') NOT NULL DEFAULT 'AGENDADO',
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizado_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_agendamento_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    CONSTRAINT fk_agendamento_servico FOREIGN KEY (servico_id) REFERENCES servicos(id)
);

-- 5. Tabela de Atendimentos (Financeiro / Histórico)
CREATE TABLE atendimentos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    cliente_id BIGINT NOT NULL,
    agendamento_id BIGINT, 
    valor_total DECIMAL(10, 2) NOT NULL,
    desconto DECIMAL(10, 2) NOT NULL DEFAULT 0.00,
    forma_pagamento ENUM('DINHEIRO', 'PIX', 'CARTAO_CREDITO', 'CARTAO_DEBITO', 'OUTRO') NOT NULL,
    data_hora DATETIME NOT NULL,
    observacoes TEXT,
    criado_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizado_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_atendimento_cliente FOREIGN KEY (cliente_id) REFERENCES clientes(id),
    CONSTRAINT fk_atendimento_agendamento FOREIGN KEY (agendamento_id) REFERENCES agendamentos(id)
);

-- 6. Tabela Associativa: Atendimentos <-> Serviços (Relacionamento N:N)
CREATE TABLE atendimento_servicos (
    atendimento_id BIGINT NOT NULL,
    servico_id BIGINT NOT NULL,
    preco_cobrado DECIMAL(10, 2) NOT NULL, 
    PRIMARY KEY (atendimento_id, servico_id),
    CONSTRAINT fk_as_atendimento FOREIGN KEY (atendimento_id) REFERENCES atendimentos(id) ON DELETE CASCADE,
    CONSTRAINT fk_as_servico FOREIGN KEY (servico_id) REFERENCES servicos(id)
);