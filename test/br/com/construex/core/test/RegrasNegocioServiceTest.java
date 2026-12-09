package br.com.construex.core.test;

import br.com.construex.core.model.Cliente;
import br.com.construex.core.model.Usuario;
import br.com.construex.core.service.AutenticacaoService;
import br.com.construex.core.service.ClienteService;
import org.junit.Test;
import static org.junit.Assert.*;

public class RegrasNegocioServiceTest {

    @Test
    public void devePermitirAcessoAosCadastrosApenasParaGerente() {
        AutenticacaoService authService = new AutenticacaoService(null);

        Usuario gerente = new Usuario(1, "joao", "João Gerente", "Gerente");
        Usuario funcionario = new Usuario(2, "ana", "Ana Funcionária", "Funcionário");

        assertTrue(authService.podeAcessarCadastros(gerente));
        assertFalse(authService.podeAcessarCadastros(funcionario));
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveBloquearCadastroDeClienteComCpfOuCnpjInvalido() throws Exception {
        ClienteService clienteService = new ClienteService(null);
        Cliente clienteInvalido = new Cliente("Carlos Souza", "12345", "Rua B, 20");

        clienteService.cadastrar(clienteInvalido);
    }

    @Test(expected = IllegalArgumentException.class)
    public void deveBloquearCadastroDeClienteComNumerosNoNome() throws Exception {
        ClienteService clienteService = new ClienteService(null);
        Cliente clienteNomeInvalido = new Cliente("Carlos 123", "12345678901", "Rua B, 20");

        clienteService.cadastrar(clienteNomeInvalido);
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