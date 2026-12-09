package br.com.construex.core.service;

import br.com.construex.core.model.Produto;
import br.com.construex.core.repository.ClienteRepository;
import br.com.construex.core.repository.ProdutoRepository;
import br.com.construex.core.repository.VendaRepository;
import java.sql.SQLException;
import java.util.List;

public class DashboardService {

    private final ProdutoRepository produtoRepository;
    private final ClienteRepository clienteRepository;
    private final VendaRepository vendaRepository;

    public DashboardService(ProdutoRepository produtoRepository,
                            ClienteRepository clienteRepository,
                            VendaRepository vendaRepository) {
        this.produtoRepository = produtoRepository;
        this.clienteRepository = clienteRepository;
        this.vendaRepository = vendaRepository;
    }

    public int obterTotalUnidadesEmEstoque() throws SQLException {
        return produtoRepository.somarTotalUnidadesEmEstoque();
    }

    public int obterTotalClientesCadastrados() throws SQLException {
        return clienteRepository.contarTotal();
    }

    public double obterFaturamentoTotal() throws SQLException {
        return vendaRepository.calcularFaturamentoTotal();
    }

    public List<Produto> obterAlertasEstoqueBaixo() throws SQLException {
        return produtoRepository.listarEstoqueBaixo();
    }
}