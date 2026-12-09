package br.com.construex.core.dao;

import br.com.construex.core.config.ConnectionFactory;
import br.com.construex.core.model.ItemPedido;
import br.com.construex.core.model.Pedido;
import br.com.construex.core.repository.VendaRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class VendaDAO implements VendaRepository {

    @Override
    public void registrarVendaCompleta(Pedido pedido) throws SQLException {
        String sqlVenda = "INSERT INTO vendas (valor_venda, nome_cliente, forma_pagamento) VALUES (?, ?, ?)";
        String sqlBaixaEstoque = "UPDATE produtos SET quantidade = quantidade - ? WHERE nome_produto = ? AND quantidade >= ?";

        Connection conn = null;
        try {
            conn = ConnectionFactory.getConnection();
            conn.setAutoCommit(false);

            // 1. Insere o cabeçalho da venda
            try (PreparedStatement pstVenda = conn.prepareStatement(sqlVenda)) {
                pstVenda.setDouble(1, pedido.calcularValorTotal());
                pstVenda.setString(2, pedido.getCliente().getNome());
                pstVenda.setString(3, pedido.getFormaPagamento());
                pstVenda.executeUpdate();
            }

            // 2. Dá baixa no estoque de TODOS os itens do pedido (corrige bug da antiga TelaVendas)
            try (PreparedStatement pstBaixa = conn.prepareStatement(sqlBaixaEstoque)) {
                for (ItemPedido item : pedido.getItens()) {
                    pstBaixa.setInt(1, item.getQuantidade());
                    pstBaixa.setString(2, item.getProduto().getNome());
                    pstBaixa.setInt(3, item.getQuantidade());

                    int linhasAfetadas = pstBaixa.executeUpdate();
                    if (linhasAfetadas == 0) {
                        throw new SQLException("Falha ao baixar estoque do produto: " + item.getProduto().getNome());
                    }
                }
            }

            conn.commit();
        } catch (SQLException e) {
            if (conn != null) {
                conn.rollback();
            }
            throw e;
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    @Override
    public double calcularFaturamentoTotal() throws SQLException {
        String sql = "SELECT COALESCE(SUM(valor_venda), 0) FROM vendas";
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql);
             ResultSet rs = pst.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);
            }
        }
        return 0.0;
    }
}
