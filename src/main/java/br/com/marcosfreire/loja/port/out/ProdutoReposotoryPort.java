package br.com.marcosfreire.loja.port.out;

import br.com.marcosfreire.loja.domain.model.Produto;
import br.com.marcosfreire.loja.port.Pagina;
import br.com.marcosfreire.loja.port.FiltroProduto;

import java.util.Optional;

public interface ProdutoReposotoryPort {

    Optional<Produto> buscaPorId(Long id);
    boolean exitePorNome(String nome);
    Pagina<Produto> listar(FiltroProduto filtro, int pagina, int tamanho);
    Produto salvar(Produto produto);
}
