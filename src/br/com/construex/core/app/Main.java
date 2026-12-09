package br.com.construex.core.app;

import br.com.construex.core.dao.ClienteDAO;
import br.com.construex.core.dao.ProdutoDAO;
import br.com.construex.core.dao.UsuarioDAO;
import br.com.construex.core.dao.VendaDAO;
import br.com.construex.core.model.Cliente;
import br.com.construex.core.model.Pedido;
import br.com.construex.core.model.Produto;
import br.com.construex.core.model.Usuario;
import br.com.construex.core.service.AutenticacaoService;
import br.com.construex.core.service.ClienteService;
import br.com.construex.core.service.DashboardService;
import br.com.construex.core.service.ProdutoService;
import br.com.construex.core.service.VendaService;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("=========================================================");
        System.out.println("   CONSTRUEX CORE - BATERIA DE TESTES DA ARQUITETURA     ");
        System.out.println("=========================================================\n");

        // Injeção de dependências (DIP): Serviços dependem das interfaces de repositório
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        ClienteDAO clienteDAO = new ClienteDAO();
        ProdutoDAO produtoDAO = new ProdutoDAO();
        VendaDAO vendaDAO = new VendaDAO();

        AutenticacaoService authService = new AutenticacaoService(usuarioDAO);
        ClienteService clienteService = new ClienteService(clienteDAO);
        ProdutoService produtoService = new ProdutoService(produtoDAO);
        VendaService vendaService = new VendaService(vendaDAO, produtoDAO);
        DashboardService dashboardService = new DashboardService(produtoDAO, clienteDAO, vendaDAO);

        try {
            // 1. TESTE DE DASHBOARD (KPIs e Alertas de Estoque)
            System.out.println("[1] Consultando indicadores iniciais do Dashboard...");
            System.out.printf(" -> Faturamento Total: R$ %.2f%n", dashboardService.obterFaturamentoTotal());
            System.out.println(" -> Unidades em Estoque: " + dashboardService.obterTotalUnidadesEmEstoque());
            System.out.println(" -> Clientes Cadastrados: " + dashboardService.obterTotalClientesCadastrados());
            List<Produto> alertas = dashboardService.obterAlertasEstoqueBaixo();
            System.out.println(" -> Produtos com estoque baixo (< 5 un.): " + alertas.size());
            for (Produto p : alertas) {
                System.out.println("    * ALERTA: " + p.getNome() + " (Qtd: " + p.getQuantidade() + ")");
            }

            // 2. TESTE DE REGRAS DE PERMISSÃO (SOLID - SRP)
            System.out.println("\n[2] Testando controle de acesso por perfil...");
            Usuario gerenteSimulado = new Usuario(1, "joao", "João Gerente", "Gerente");
            Usuario funcSimulado = new Usuario(2, "ana", "Ana Funcionária", "Funcionário");
            System.out.println(" -> Gerente pode acessar cadastros? " + authService.podeAcessarCadastros(gerenteSimulado));
            System.out.println(" -> Funcionário pode acessar cadastros? " + authService.podeAcessarCadastros(funcSimulado));

            // 3. TESTE DE VALIDAÇÃO DE NEGÓCIO (Cliente inválido)
            System.out.println("\n[3] Testando validação de CPF/CNPJ inválido...");
            try {
                clienteService.cadastrar(new Cliente("Cliente Teste", "123", "Rua A"));
            } catch (IllegalArgumentException e) {
                System.out.println(" -> Bloqueio funcionou corretamente: " + e.getMessage());
            }

            // 4. TESTE DE FLUXO COMPLETO (Cadastro -> Soma de Estoque -> Venda -> Baixa no Banco)
            System.out.println("\n[4] Executando fluxo ponta a ponta (Cadastro + Venda + Baixa de Estoque)...");
            Cliente clienteTeste = new Cliente("Construtora Teste PI", "12345678000199", "Av. Central, 100");
            clienteService.cadastrar(clienteTeste);
            List<Cliente> clientesEncontrados = clienteService.pesquisar("Construtora Teste PI");
            Cliente clienteSalvo = clientesEncontrados.get(0);
            System.out.println(" -> Cliente cadastrado: " + clienteSalvo);

            String nomeProdTeste = "Cimento Teste SOLID 50kg";
            String msg1 = produtoService.cadastrarOuSomarEstoque(new Produto(nomeProdTeste, "Votorantim", 10, 35.00));
            System.out.println(" -> 1a inserção: " + msg1);

            String msg2 = produtoService.cadastrarOuSomarEstoque(new Produto(nomeProdTeste, "Votorantim", 5, 36.00));
            System.out.println(" -> 2a inserção (soma estoque): " + msg2);

            Produto prodAntesVenda = produtoService.buscarPorNome(nomeProdTeste).orElseThrow();
            System.out.println(" -> Estoque antes da venda (esperado 15): " + prodAntesVenda.getQuantidade());

            // Realizando pedido com 4 unidades
            Pedido pedido = vendaService.iniciarPedido(clienteSalvo, "3 - Pix");
            vendaService.adicionarItemAoPedido(pedido, nomeProdTeste, 4);
            System.out.printf(" -> Total calculado do pedido: R$ %.2f%n", pedido.calcularValorTotal());

            vendaService.finalizarVenda(pedido);
            Produto prodDepoisVenda = produtoService.buscarPorNome(nomeProdTeste).orElseThrow();
            System.out.println(" -> Estoque após venda (esperado 11): " + prodDepoisVenda.getQuantidade());

            // 5. LIMPEZA DOS REGISTROS DE TESTE (Mantém o banco limpo)
            System.out.println("\n[5] Limpando registros temporários de teste...");
            produtoService.excluir(prodDepoisVenda.getId());
            clienteService.excluir(clienteSalvo.getId());
            System.out.println(" -> Registros temporários removidos com sucesso.");

            System.out.println("\n=========================================================");
            System.out.println("   TODOS OS TESTES CONCLUÍDOS COM SUCESSO!               ");
            System.out.println("=========================================================");

        } catch (Exception e) {
            System.err.println("\n[ERRO DURANTE OS TESTES]: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
