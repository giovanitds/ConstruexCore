package br.com.construex.core.dao;

import br.com.construex.core.config.ConnectionFactory;
import br.com.construex.core.model.Produto;
import br.com.construex.core.repository.ProdutoRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProdutoDAO implements ProdutoRepository {

    @Override
    public void salvar(Produto produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome_produto, fornecedor, quantidade, preco) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, produto.getNome());
            pst.setString(2, produto.getFornecedor());
            pst.setInt(3, produto.getQuantidade());
            pst.setDouble(4, produto.getPreco());
            pst.executeUpdate();
        }
    }

    @Override
    public void atualizar(Produto produto) throws SQLException {
        String sql = "UPDATE produtos SET nome_produto = ?, fornecedor = ?, quantidade = ?, preco = ? WHERE id_produto = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, produto.getNome());
            pst.setString(2, produto.getFornecedor());
            pst.setInt(3, produto.getQuantidade());
            pst.setDouble(4, produto.getPreco());
            pst.setInt(5, produto.getId());
            pst.executeUpdate();
        }
    }

    @Override
    public void somarEstoqueEAtualizarPreco(int idProduto, int quantidadeAdicional, double novoPreco) throws SQLException {
        String sql = "UPDATE produtos SET quantidade = quantidade + ?, preco = ? WHERE id_produto = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, quantidadeAdicional);
            pst.setDouble(2, novoPreco);
            pst.setInt(3, idProduto);
            pst.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM produtos WHERE id_produto = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();
        }
    }

    @Override
    public Optional<Produto> buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT id_produto, nome_produto, fornecedor, quantidade, preco FROM produtos WHERE nome_produto = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, nome);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearProduto(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Produto> pesquisar(String termo) throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT id_produto, nome_produto, fornecedor, quantidade, preco FROM produtos WHERE nome_produto LIKE ? OR id_produto LIKE ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            String filtro = (termo == null ? "" : termo.trim()) + "%";
            pst.setString(1, filtro);
            pst.setString(2, filtro);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearProduto(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public List<Produto> listarEstoqueBaixo() throws SQLException {
        List<Produto> lista = new ArrayList<>();
        String sql = "SELECT id_produto, nome_produto, fornecedor, quantidade, preco FROM produtos WHERE quantidade < ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, Produto.LIMITE_ESTOQUE_BAIXO);
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearProduto(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public int somarTotalUnidadesEmEstoque() throws SQLException {
        String sql = "SELECT COALESCE(SUM(quantidade), 0) FROM produtos";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    private Produto mapearProduto(ResultSet rs) throws SQLException {
        return new Produto(
                rs.getInt("id_produto"),
                rs.getString("nome_produto"),
                rs.getString("fornecedor"),
                rs.getInt("quantidade"),
                rs.getDouble("preco")
        );
    }
}
