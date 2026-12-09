package br.com.construex.core.test;

import br.com.construex.core.model.Produto;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProdutoTest {

    @Test
    public void deveIdentificarEstoqueBaixoQuandoAbaixoDeCincoUnidades() {
        Produto produtoCritico = new Produto(1, "Cimento Campeão 25kg", "Votorantim", 4, 22.00);
        assertTrue(produtoCritico.precisaReposicao());
    }

    @Test
    public void naoDeveAlertarEstoqueBaixoQuandoIgualOuAcimaDeCincoUnidades() {
        Produto produtoNormal = new Produto(2, "Areia Média m³", "Mineradora SC", 5, 110.00);
        assertFalse(produtoNormal.precisaReposicao());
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