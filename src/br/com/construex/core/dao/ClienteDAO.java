package br.com.construex.core.dao;

import br.com.construex.core.config.ConnectionFactory;
import br.com.construex.core.model.Cliente;
import br.com.construex.core.repository.ClienteRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteDAO implements ClienteRepository {

    @Override
    public void salvar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (nome, cpf_cnpj, endereco) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, cliente.getNome());
            pst.setString(2, cliente.getCpfCnpj());
            pst.setString(3, cliente.getEndereco());
            pst.executeUpdate();
        }
    }

    @Override
    public void atualizar(Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nome = ?, cpf_cnpj = ?, endereco = ? WHERE id_cliente = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, cliente.getNome());
            pst.setString(2, cliente.getCpfCnpj());
            pst.setString(3, cliente.getEndereco());
            pst.setInt(4, cliente.getId());
            pst.executeUpdate();
        }
    }

    @Override
    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id_cliente = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            pst.executeUpdate();
        }
    }

    @Override
    public Optional<Cliente> buscarPorId(int id) throws SQLException {
        String sql = "SELECT id_cliente, nome, cpf_cnpj, endereco FROM clientes WHERE id_cliente = ?";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setInt(1, id);
            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearCliente(rs));
                }
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Cliente> pesquisar(String termo) throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente, nome, cpf_cnpj, endereco FROM clientes WHERE nome LIKE ? OR id_cliente LIKE ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            String filtro = (termo == null ? "" : termo.trim()) + "%";
            pst.setString(1, filtro);
            pst.setString(2, filtro);

            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearCliente(rs));
                }
            }
        }
        return lista;
    }

    @Override
    public int contarTotal() throws SQLException {
        String sql = "SELECT COUNT(*) FROM clientes";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }
        }
        return 0;
    }

    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getInt("id_cliente"),
                rs.getString("nome"),
                rs.getString("cpf_cnpj"),
                rs.getString("endereco")
        );
    }
}
