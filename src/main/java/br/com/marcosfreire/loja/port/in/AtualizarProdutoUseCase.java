package br.com.marcosfreire.loja.port.in;

import br.com.marcosfreire.loja.domain.model.Produto;

public interface AtualizarProdutoUseCase {
    Produto executar(AtualizarProdutoCommand comando);
}
