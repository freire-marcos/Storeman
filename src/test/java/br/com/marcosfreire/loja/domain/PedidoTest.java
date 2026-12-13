package br.com.marcosfreire.loja.domain;

import br.com.marcosfreire.loja.domain.exeption.EstoqueInsuficienteException;
import br.com.marcosfreire.loja.domain.model.*;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


import java.math.BigDecimal;

class PedidoTest {
    private final Categoria livros = new Categoria(1L, "Livros");
    private Produto produto(long id, int estoque) {
        return new Produto(id, "Produto " + id,
                null, new BigDecimal("10.00"), estoque, true, livros, 0L);
    }

    @Test
    void confirmarSemEstoqueNaoAlteraNenhumProduto() {
        Produto comEstoque = produto(1, 5);
        Produto semEstoque = produto(2, 0);
        Pedido pedido = Pedido.novo(10L);
        pedido.adicionarItem(comEstoque, 2);
        pedido.adicionarItem(semEstoque, 1);

        assertThatThrownBy(pedido::confirmar).isInstanceOf(EstoqueInsuficienteException.class);
        assertThat(comEstoque.getEstoque()).isEqualTo(5);
        assertThat(pedido.getStatus()).isEqualTo(StatusPedido.ABERTO);
    }

    @Test
    void confirmarBaixaEstoque() {
        Produto produto = produto(1, 5);
        Pedido pedido = Pedido.novo(10L);
        pedido.adicionarItem(produto, 2);

        pedido.confirmar();

        assertThat(produto.getEstoque()).isEqualTo(3);
        assertThat(pedido.getStatus()).isEqualTo(StatusPedido.CONFIRMADO);
    }

    @Test
    void cancelarPedidoConfirmadoDevolveEstoque() {
        Produto produto = produto(1, 5);
        Pedido pedido = Pedido.novo(10L);
        pedido.adicionarItem(produto, 2);
        pedido.confirmar();

        pedido.cancelar();

        assertThat(produto.getEstoque()).isEqualTo(5);
        assertThat(pedido.getStatus()).isEqualTo(StatusPedido.CANCELADO);
    }

    @Test
    void pedidoCanceladoNaoPodeSerConfirmado() {
        Produto produto = produto(1, 10);
        Pedido pedido = Pedido.novo(10L);
        pedido.adicionarItem(produto, 2);
        pedido.adicionarItem(produto, 3);

        assertThat(pedido.getItens())
                .singleElement()
                .extracting(ItemPedido::getQuantidade)
                .isEqualTo(5);

        assertThat(pedido.getTotal()).isEqualByComparingTo("50.00");
    }
}
