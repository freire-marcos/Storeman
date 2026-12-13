package br.com.marcosfreire.loja.port.out;

import br.com.marcosfreire.loja.domain.model.Pedido;
import br.com.marcosfreire.loja.domain.model.StatusPedido;
import br.com.marcosfreire.loja.port.Pagina;

import java.util.Optional;

public interface PedidoRepositoryPort {
    Optional<Pedido> buscarComItens(Long id);
    Pagina<Pedido> listarPorStatus(StatusPedido status, int pagina, int tamanho);
    Pedido salvar(Pedido pedido);
}
