package br.com.marcosfreire.loja.domain.exeption;

public class RecursoNaoEncontradoException extends DomainExeption{
    public RecursoNaoEncontradoException(String recurso, Object id) {
        super(recurso + " " + id + " não existe");
    }
}
