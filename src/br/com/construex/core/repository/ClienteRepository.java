package br.com.construex.core.repository;

import br.com.construex.core.model.Cliente;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ClienteRepository {
    void salvar(Cliente cliente) throws SQLException;
    void atualizar(Cliente cliente) throws SQLException;
    void excluir(int id) throws SQLException;
    Optional<Cliente> buscarPorId(int id) throws SQLException;
    List<Cliente> pesquisar(String termo) throws SQLException;
    int contarTotal() throws SQLException;
}