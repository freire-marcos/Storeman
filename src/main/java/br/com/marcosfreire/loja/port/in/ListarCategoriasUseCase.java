package br.com.marcosfreire.loja.port.in;

import br.com.marcosfreire.loja.domain.model.Categoria;

import java.util.List;

public interface ListarCategoriasUseCase {
    List<Categoria> listar();
}
