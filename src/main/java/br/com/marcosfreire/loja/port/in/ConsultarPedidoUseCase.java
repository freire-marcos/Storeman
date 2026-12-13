package br.com.marcosfreire.loja.port.in;

import br.com.marcosfreire.loja.domain.model.Pedido;

public interface ConsultarPedidoUseCase {
    Pedido buscar(Long id);
}
