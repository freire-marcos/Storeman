package br.com.marcosfreire.loja.port.in;

import java.math.BigDecimal;

public record AtualizarProdutoCommand(Long id, String nome, String descricao,
                                      BigDecimal preco, int estoque, Long categoriaId, Long versao) {
}
