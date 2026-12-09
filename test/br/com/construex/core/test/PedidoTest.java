package br.com.construex.core.test;

import br.com.construex.core.model.Cliente;
import br.com.construex.core.model.ItemPedido;
import br.com.construex.core.model.Pedido;
import br.com.construex.core.model.Produto;
import org.junit.Test;
import static org.junit.Assert.*;

public class PedidoTest {

    @Test
    public void deveCalcularSubtotalDoItemCorretamente() {
        Produto cimento = new Produto(1, "Cimento CP-II 50kg", "Votorantim", 20, 35.50);
        ItemPedido item = new ItemPedido(cimento, 4);

        assertEquals(142.00, item.getSubtotal(), 0.001);
    }

    @Test
    public void deveCalcularValorTotalDeMultiplosItensNoPedido() {
        Cliente cliente = new Cliente(1, "Construtora Horizonte", "12345678000199", "Av. Central, 100");
        Produto cimento = new Produto(1, "Cimento CP-II 50kg", "Votorantim", 20, 35.00);
        Produto tijolo = new Produto(2, "Tijolo Cerâmico", "Cerâmica Sul", 500, 1.50);

        Pedido pedido = new Pedido(cliente, "3 - Pix");
        pedido.adicionarItem(cimento, 2); // 70,00
        pedido.adicionarItem(tijolo, 10); // 15,00

        assertEquals(85.00, pedido.calcularValorTotal(), 0.001);
        assertEquals(2, pedido.getItens().size());
    }

    @Test(expected = IllegalStateException.class)
    public void deveLancarExcecaoQuandoQuantidadeExcederEstoqueDisponivel() {
        Cliente cliente = new Cliente(1, "João Silva", "12345678901", "Rua A, 10");
        Produto argamassa = new Produto(3, "Argamassa AC-III", "Quartzolit", 3, 28.00);

        Pedido pedido = new Pedido(cliente, "1 - Dinheiro");
        pedido.adicionarItem(argamassa, 5); // Deve lançar IllegalStateException
    }
    
    public static void main(String[] args) {
        PedidoTest teste = new PedidoTest();
        teste.deveCalcularSubtotalDoItemCorretamente();
        teste.deveCalcularValorTotalDeMultiplosItensNoPedido();
        try {
            teste.deveLancarExcecaoQuandoQuantidadeExcederEstoqueDisponivel();
            throw new AssertionError("Esperava IllegalStateException");
        } catch (IllegalStateException ex) {
            System.out.println("PedidoTest: todos os cenarios passaram com sucesso!");
        }
    }
}