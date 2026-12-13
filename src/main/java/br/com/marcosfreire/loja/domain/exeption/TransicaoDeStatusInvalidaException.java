package br.com.marcosfreire.loja.domain.exeption;

import br.com.marcosfreire.loja.domain.model.StatusPedido;

public class TransicaoDeStatusInvalidaException extends DomainExeption{
    public TransicaoDeStatusInvalidaException(StatusPedido atual, StatusPedido destino) {
        super("Pedido " + atual + " não pode passar para " + destino);
    }
}
