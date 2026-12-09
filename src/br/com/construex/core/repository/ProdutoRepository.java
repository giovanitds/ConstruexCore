package br.com.construex.core.repository;

import br.com.construex.core.model.Produto;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ProdutoRepository {
    void salvar(Produto produto) throws SQLException;
    void atualizar(Produto produto) throws SQLException;
    void somarEstoqueEAtualizarPreco(int idProduto, int quantidadeAdicional, double novoPreco) throws SQLException;
    void excluir(int id) throws SQLException;
    Optional<Produto> buscarPorNome(String nome) throws SQLException;
    List<Produto> pesquisar(String termo) throws SQLException;
    List<Produto> listarEstoqueBaixo() throws SQLException;
    int somarTotalUnidadesEmEstoque() throws SQLException;
}