
CREATE DATABASE Qsabor;

USE Qsabor;

CREATE TABLE cliente (
    pk_id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    CPF   VARCHAR(14) NOT NULL UNIQUE,
    Nome  VARCHAR(150) NOT NULL,
    Email VARCHAR(150) NOT NULL,
    RGM   VARCHAR(11) NOT NULL,
    Senha VARCHAR(32) NOT NULL
);

CREATE TABLE pedido (
    Id_ped      INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    CPF         VARCHAR(14),
    Quantidade  INT NOT NULL,
    Data        DATE NOT NULL,
    valor_total DOUBLE NOT NULL,
    FOREIGN KEY (CPF) REFERENCES cliente(CPF)
);

CREATE TABLE pagamento (
    id_Pg          INT PRIMARY KEY NOT NULL AUTO_INCREMENT,
    id_ped         INT,
    data_pagamento DATE DEFAULT CURRENT_TIMESTAMP(),
    valor_total    DOUBLE NOT NULL,
    FOREIGN KEY (Id_ped) REFERENCES pedido(Id_ped)
);

CREATE TABLE item_pedido (
    pk_id       INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    Id_item     INT NOT NULL,
    Id_ped      INT NOT NULL,
    Tipo        VARCHAR(150) NOT NULL,
    Quantidade  INT NOT NULL,
    valor_total DOUBLE NOT NULL,
    FOREIGN KEY (id_ped) REFERENCES pedido(Id_ped)
);

CREATE TABLE adicional (
    id_adicional INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(50) NOT NULL UNIQUE,
    preco DECIMAL(10,2) NOT NULL
);

INSERT INTO adicional (nome, preco) VALUES
('croissant', 10.00),
('paodequeijo', 8.00),
('quatroqueijos', 3.50),
('presuntoequeijo', 4.50),
('requeijao', 1.00),
('frangocomcatupiry', 2.00);

SELECT * FROM cliente;
