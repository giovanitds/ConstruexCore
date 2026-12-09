package br.com.construex.core.repository;

import br.com.construex.core.model.Pedido;
import java.sql.SQLException;

public interface VendaRepository {
    void registrarVendaCompleta(Pedido pedido) throws SQLException;
    double calcularFaturamentoTotal() throws SQLException;
}