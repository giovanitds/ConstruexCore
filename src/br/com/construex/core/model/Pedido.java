package br.com.construex.core.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Entidade de domínio limpa: não realiza I/O de console (System.out)
 * nem chamadas diretas a banco de dados.
 */
public class Pedido {
    private int id;
    private Cliente cliente;
    private String formaPagamento;
    private final List<ItemPedido> itens;

    public Pedido(Cliente cliente, String formaPagamento) {
        this.cliente = cliente;
        this.formaPagamento = formaPagamento;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(Produto produto, int quantidade) {
        if (produto.getQuantidade() < quantidade) {
            throw new IllegalStateException(
                    "Estoque insuficiente para '" + produto.getNome() + "'. Disponível: " + produto.getQuantidade()
            );
        }
        this.itens.add(new ItemPedido(produto, quantidade));
    }

    public double calcularValorTotal() {
        double total = 0.0;
        for (ItemPedido item : itens) {
            total += item.getSubtotal();
        }
        return total;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public String getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(String formaPagamento) { this.formaPagamento = formaPagamento; }

    public List<ItemPedido> getItens() {
        return Collections.unmodifiableList(itens);
    }
}