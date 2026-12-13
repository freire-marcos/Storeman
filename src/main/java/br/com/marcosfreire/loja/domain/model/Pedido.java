package br.com.marcosfreire.loja.domain.model;

import br.com.marcosfreire.loja.domain.exeption.DomainExeption;
import br.com.marcosfreire.loja.domain.exeption.EstoqueInsuficienteException;
import br.com.marcosfreire.loja.domain.exeption.RecursoNaoEncontradoException;
import br.com.marcosfreire.loja.domain.exeption.TransicaoDeStatusInvalidaException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class Pedido {
    private final Long id;
    private final Long clientId;
    private final List<ItemPedido> itens;
    private final LocalDateTime criadoEm;
    private StatusPedido status;

    public Pedido(Long id, Long clientId, List<ItemPedido> itens, StatusPedido status, LocalDateTime criadoEm) {
        this.id = id;
        this.clientId = Objects.requireNonNull(clientId, "Cliente obrigatório");
        this.itens = new ArrayList<>(itens);
        this.status = Objects.requireNonNull(status);
        this.criadoEm = Objects.requireNonNull(criadoEm);
    }

    public static Pedido novo(Long clientId) {
        return new Pedido(null, clientId, List.of(), StatusPedido.ABERTO, LocalDateTime.now());
    }

    public void adicionarItem(Produto produto, int quantidade) {
        exigirAberto();
        if (!produto.isAtivo()) {
            throw new DomainExeption("Produto inativo: " + produto.getNome());
        }
        itens.stream()
                .filter(item -> item.getProduto().getId().equals(produto.getId()))
                .findFirst()
                .ifPresentOrElse(
                        existente -> existente.somar(quantidade),
                        () -> itens.add(new ItemPedido(null, produto, quantidade, produto.getPreco())));

    }

    public void removerItem(Long produtoId) {
        exigirAberto();
        boolean rermoveu = itens.removeIf(item -> item.getProduto().getId().equals(produtoId));
        if (!rermoveu) {

            throw new RecursoNaoEncontradoException("Item do produto", produtoId);
        }
    }

    public void confirmar() {
        exigirTransicao(StatusPedido.CONFIRMADO);
        if (itens.isEmpty()) {
            throw new DomainExeption("Pedido sem itens não pode ser confirmado");
        }
        for (ItemPedido item : itens) {
            Produto produto = item.getProduto();
            if (!produto.temEstoque(item.getQuantidade())) {
                throw new EstoqueInsuficienteException(produto.getNome(), produto.getEstoque(), item.getQuantidade());
            }
        }
        itens.forEach(item -> item.getProduto().baixarEstoque(item.getQuantidade()));
        status = StatusPedido.CONFIRMADO;
    }

    public void cancelar() {
        exigirTransicao(StatusPedido.CANCELADO);
        if (status == StatusPedido.CONFIRMADO) {
            itens.forEach(item -> item.getProduto().devolverEstoque(item.getQuantidade()));
        }
        status = StatusPedido.CANCELADO;
    }

    public BigDecimal getTotal() {
        return itens.stream().map(ItemPedido::subtotal).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    private void exigirTransicao(StatusPedido destino) {
        if (!status.podeIrPara(destino)) {
            throw new TransicaoDeStatusInvalidaException(status, destino);
        }
    }

    private void exigirAberto() {
        if (status != StatusPedido.ABERTO) {
            throw new DomainExeption("Pedido não está aberto");
        }
    }

    public Long getId() {
        return id;
    }

    public Long getClientId() {
        return clientId;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public StatusPedido getStatus() {
        return status;
    }
}
