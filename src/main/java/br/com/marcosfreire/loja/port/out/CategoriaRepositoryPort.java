package br.com.marcosfreire.loja.port.out;

import br.com.marcosfreire.loja.domain.model.Categoria;

import java.util.List;
import java.util.Optional;

public interface CategoriaRepositoryPort {
    Optional<Categoria> buscarPorId(Long id);
    List<Categoria> listarTodas();
}
