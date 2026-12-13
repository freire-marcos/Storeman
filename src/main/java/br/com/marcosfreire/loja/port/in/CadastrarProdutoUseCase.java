package br.com.marcosfreire.loja.port.in;

import br.com.marcosfreire.loja.domain.model.Produto;

public interface CadastrarProdutoUseCase {
    Produto executar(CadastrarProdutoCommand comando);
}
