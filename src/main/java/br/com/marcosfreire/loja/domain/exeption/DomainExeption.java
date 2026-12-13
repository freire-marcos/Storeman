package br.com.marcosfreire.loja.domain.exeption;

public class DomainExeption extends RuntimeException {
    public DomainExeption(String message) {
        super(message);
    }
}