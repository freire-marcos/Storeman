package br.com.marcosfreire.loja.port.in;

import br.com.marcosfreire.loja.domain.model.Produto;
import br.com.marcosfreire.loja.port.FiltroProduto;
import br.com.marcosfreire.loja.port.Pagina;

public interface ConsultarProdutoUseCase {
    Pagina<Produto> listar(FiltroProduto filtro, int pagina, int tamanho);
    Produto buscar(Long id);
}
