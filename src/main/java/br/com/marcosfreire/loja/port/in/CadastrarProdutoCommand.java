package br.com.marcosfreire.loja.port.in;

import java.math.BigDecimal;

public record CadastrarProdutoCommand(String nome, String descricao, BigDecimal preco, int estoque, Long categoriaId) {
}
