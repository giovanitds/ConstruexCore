package br.com.construex.core.service;

import br.com.construex.core.model.Cliente;
import br.com.construex.core.model.Pedido;
import br.com.construex.core.model.Produto;
import br.com.construex.core.repository.ProdutoRepository;
import br.com.construex.core.repository.VendaRepository;
import java.sql.SQLException;

public class VendaService {

    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;

    public VendaService(VendaRepository vendaRepository, ProdutoRepository produtoRepository) {
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;
    }

    public Pedido iniciarPedido(Cliente cliente, String formaPagamento) {
        if (cliente == null) {
            throw new IllegalArgumentException("Selecione um cliente antes de iniciar o pedido.");
        }
        if (formaPagamento == null || formaPagamento.trim().isEmpty()) {
            throw new IllegalArgumentException("Informe uma forma de pagamento válida.");
        }
        return new Pedido(cliente, formaPagamento.trim());
    }

    public void adicionarItemAoPedido(Pedido pedido, String nomeProduto, int quantidadeDesejada) throws SQLException {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido não inicializado.");
        }
        if (quantidadeDesejada <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior que zero.");
        }

        Produto produto = produtoRepository.buscarPorNome(nomeProduto)
                .orElseThrow(() -> new IllegalArgumentException("Produto não encontrado: " + nomeProduto));

        if (produto.getQuantidade() <= 0) {
            throw new IllegalStateException("Produto indisponível! Estoque zerado.");
        }

        pedido.adicionarItem(produto, quantidadeDesejada);
    }

    public void finalizarVenda(Pedido pedido) throws SQLException {
        if (pedido == null || pedido.getItens().isEmpty()) {
            throw new IllegalStateException("Não é possível finalizar uma venda com o carrinho vazio.");
        }
        vendaRepository.registrarVendaCompleta(pedido);
    }
}
