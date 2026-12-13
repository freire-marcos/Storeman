package br.com.marcosfreire.loja.port;

import java.math.BigDecimal;

public record FiltroProduto(String nome, Long categoriaId, BigDecimal precoMin, BigDecimal precoMax, Boolean ativo) {
    public static FiltroProduto vazio() {
        return new FiltroProduto(null, null, null, null, null);
    }
}
