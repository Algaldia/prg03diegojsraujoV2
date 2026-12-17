/* 
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Other/SQLTemplate.sql to edit this template
 */
/**
 * Author:  guest
 * Created: Dec 16, 2026
 */

CREATE TABLE usuarios (
    codigo BIGINT PRIMARY KEY,
    nome VARCHAR(255),
    cpf VARCHAR(255),
    genero VARCHAR(255),
    data_nascimento VARCHAR(255),
    telefone VARCHAR(255),
    visivel BOOLEAN NOT NULL DEFAULT TRUE,
    cargo VARCHAR(50),
    login VARCHAR(255),
    senha VARCHAR(255)
);