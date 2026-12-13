package br.com.marcosfreire.loja.domain.model;

import br.com.marcosfreire.loja.domain.exeption.DomainExeption;
import br.com.marcosfreire.loja.domain.exeption.EstoqueInsuficienteException;

import java.math.BigDecimal;
import java.util.Objects;

public class Produto {
    private final Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private int estoque;
    private boolean ativo;
    private Categoria categoria;
    private final Long versao;

    public Produto(Long id, String nome, String descricao,
                   BigDecimal preco, int estoque, boolean ativo, Categoria categoria, Long versao) {
        this.id = id;
        this.categoria = Objects.requireNonNull(categoria, "Categoria é obrigatória");
        this.versao = versao;
        this.ativo = ativo;
        this.estoque = estoque;

        renomear(nome);
        alterarPreco(preco);
        ajustarEstoque(estoque);
        alterarCategoria(categoria);
        alterarDescricao(descricao);
    }

    public static Produto novo(String nome, String descricao, BigDecimal preco,
                               int estoque, Categoria categoria) {
        return new Produto(null, nome, descricao, preco, estoque, true, categoria, null);
    }

    public void renomear(String novoNome) {
        if (novoNome == null || novoNome.isBlank()) {
            throw new DomainExeption("Nome é obrigatório");
        }
        this.nome = novoNome.trim();
    }

    public void alterarDescricao(String novaDescricao) {
        this.descricao = novaDescricao;
    }

    public void alterarPreco(BigDecimal novoPreco) {
        if (novoPreco == null || novoPreco.signum() < 0) {
            throw new DomainExeption("Preço deve ser positivo");
        }
        this.preco = novoPreco;
    }

    public void alterarCategoria(Categoria novaCategoria) {
        this.categoria = Objects.requireNonNull(novaCategoria, "Categoria é obrigatória");
    }

    public void ajustarEstoque(int novoEstoque) {
        if (novoEstoque < 0) {
            throw new DomainExeption("Estoque não pode ser negativo");
        }
        this.estoque = novoEstoque;
    }

    public boolean temEstoque(int quantidade) {
        return estoque >= quantidade;
    }

    public void baixarEstoque(int quantidade) {
        if (!temEstoque(quantidade)) {
            throw new EstoqueInsuficienteException(nome, estoque, quantidade);
        }
        this.estoque -= quantidade;
    }

    public void devolverEstoque(int quantidade) {
        this.estoque += quantidade;
    }

    public void desativar() {
        this.ativo = false;
    }

    public Long getId() {
        return id;
    }
    public String getNome() {
        return nome;
    }
    public String getDescricao() {
        return descricao;
    }
    public BigDecimal getPreco() {
        return preco;
    }
    public int getEstoque() {
        return estoque;
    }
    public boolean isAtivo() {
        return ativo;
    }
    public Categoria getCategoria() {
        return categoria;
    }
    public Long getVersao() {
        return versao;
    }
}