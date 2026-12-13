package br.com.marcosfreire.loja.domain.model;

public enum StatusPedido {
    ABERTO, CONFIRMADO, CANCELADO;

    public boolean podeIrPara(StatusPedido destino) {
        return switch (this) {
            case ABERTO -> destino == CONFIRMADO || destino == CANCELADO;
            case CONFIRMADO -> destino == CANCELADO;
            case CANCELADO -> false;
        };
    }
}
