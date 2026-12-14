package br.com.marcosfreire.loja.domain.model;

import br.com.marcosfreire.loja.domain.exeption.DomainExeption;

import java.math.BigDecimal;
import java.util.Objects;

public final class ItemPedido {
    private final Long id;
    private final Produto produto;
    private final BigDecimal precoUnitario;
    private int quantidade;

    public ItemPedido(Long id, Produto produto, int quantidade, BigDecimal precoUnitario) {
        if (quantidade <=0) {
            throw new DomainExeption("Quantidade dever ser positiva");
        }
        this.id = id;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = Objects.requireNonNull(precoUnitario);
    }

    void somar(int mais) {
        if (mais <= 0) {
            throw new DomainExeption("Quantidade deve ser positiva");
        }
        this.quantidade += mais;
    }

    public BigDecimal subtotal() {
        return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
    }

    public Long getId() {
        return id;
    }
    public Produto getProduto() {
        return produto;
    }
    public BigDecimal getPrecoUnitario() {
        return precoUnitario;
    }
    public int getQuantidade() {
        return quantidade;
    }
}
