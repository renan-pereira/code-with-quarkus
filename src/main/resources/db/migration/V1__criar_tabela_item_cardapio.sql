CREATE TABLE ItemCardapio (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao VARCHAR(1000),
    categoria ENUM('ENTRADAS', 'PRINCIPAIS', 'SOBREMESAS', 'BEBIDAS') NOT NULL,
    preco DECIMAL(10, 2) NOT NULL,
    precoPromocional DECIMAL(10, 2)
);

CREATE TABLE ItemCardapio_SEQ (
    next_val BIGINT
);