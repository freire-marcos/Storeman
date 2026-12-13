package br.com.marcosfreire.loja.domain.exeption;

public class EstoqueInsuficienteException extends DomainExeption{
    public EstoqueInsuficienteException(String produto, int disponivel, int solicitado) {
        super("Estoque insuficiente para %s: disponivel %d, solicitado %d".formatted(produto, disponivel, solicitado));
    }
}