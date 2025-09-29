package com.estudo.model;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "ItemCardapio")
public class ItemCardapio extends PanacheEntity {

    @Column(length = 100, nullable = false)
    public String nome;

    @Column(length = 1000)
    public String descricao;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    public Categoria categoria;

    @Column(nullable = false, precision = 10, scale = 2)
    public BigDecimal preco;

    @Column(precision = 10, scale = 2)
    public BigDecimal precoPromocional;

    public enum Categoria {
        ENTRADAS,
        PRINCIPAIS,
        SOBREMESAS,
        BEBIDAS
    }
}