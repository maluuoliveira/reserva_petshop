package org.example.interfaces;

import java.util.List;
import java.util.Optional;

/** Contrato genérico de operações de persistência do projeto. */
public interface Repositorio<T, ID> {
    T salvar(T entidade);
    T atualizar(T entidade);
    Optional<T> buscarPorId(ID id);
    List<T> listar();
    boolean excluir(ID id);
}
