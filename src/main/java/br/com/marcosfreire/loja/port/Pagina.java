package br.com.marcosfreire.loja.port;

import java.util.List;
import java.util.function.Function;

public record Pagina<T>(List<T> itens, long total, int pagina, int tamanho) {

    public <R> Pagina<R> map(Function<T, R> conversor) {
        return new Pagina<>(itens.stream().map(conversor).toList(), total, pagina, tamanho);
    }
}
