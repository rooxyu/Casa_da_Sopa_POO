-- API acadêmica Casa da Sopa: cinco tabelas independentes.
-- Executar uma vez em um banco novo. Não altera o banco do PI.
CREATE DATABASE casa_da_sopa_api CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE casa_da_sopa_api;

CREATE TABLE Usuario (
    idUsuario INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telefone VARCHAR(20) NOT NULL UNIQUE,
    senha VARCHAR(150) NOT NULL,
    cargo VARCHAR(40) NOT NULL,
    comissao DECIMAL(5,2) NULL,
    isAtivo BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (idUsuario)
) ENGINE=InnoDB;

CREATE TABLE Cliente (
    idCliente INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    telefone VARCHAR(20) NOT NULL UNIQUE,
    isAtivo BOOLEAN NOT NULL DEFAULT TRUE,
    idUsuario INT NOT NULL,
    PRIMARY KEY (idCliente)
) ENGINE=InnoDB;

CREATE TABLE Endereco (
    idEndereco INT NOT NULL AUTO_INCREMENT,
    cidade VARCHAR(50) NOT NULL,
    bairro VARCHAR(50) NOT NULL,
    nomeLogradouro VARCHAR(100) NOT NULL,
    tipoLogradouro VARCHAR(20) NOT NULL,
    cep VARCHAR(8) NOT NULL,
    isAtivo BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (idEndereco)
) ENGINE=InnoDB;

CREATE TABLE Produto (
    idProduto INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(150) NOT NULL,
    descricao VARCHAR(255) NOT NULL,
    precoUnitario DECIMAL(10,2) NOT NULL,
    estoqueAtual INT NOT NULL DEFAULT 0,
    estoqueMinimo INT NOT NULL DEFAULT 0,
    isAtivo BOOLEAN NOT NULL DEFAULT TRUE,
    PRIMARY KEY (idProduto)
) ENGINE=InnoDB;


CREATE TABLE Vendas (
    idVenda INT NOT NULL AUTO_INCREMENT,
    dataVenda DATETIME NOT NULL,
    valorTotal DECIMAL(10,2) NOT NULL,
    formaPagamento VARCHAR(30) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'em_aberto',
    observacao VARCHAR(255) NULL,
    idCliente INT NOT NULL,
    idUsuario INT NOT NULL,
    idEndereco INT NOT NULL,
    dataPagamento DATETIME NULL,
    PRIMARY KEY (idVenda)
) ENGINE=InnoDB;
