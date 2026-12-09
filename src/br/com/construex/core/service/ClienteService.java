package br.com.construex.core.service;

import br.com.construex.core.model.Cliente;
import br.com.construex.core.repository.ClienteRepository;
import java.sql.SQLException;
import java.util.List;

public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public void cadastrar(Cliente cliente) throws SQLException {
        validarCliente(cliente);
        clienteRepository.salvar(cliente);
    }

    public void atualizar(Cliente cliente) throws SQLException {
        if (cliente.getId() <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido para atualização.");
        }
        validarCliente(cliente);
        clienteRepository.atualizar(cliente);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido para exclusão.");
        }
        clienteRepository.excluir(id);
    }

    public List<Cliente> pesquisar(String termo) throws SQLException {
        return clienteRepository.pesquisar(termo);
    }

    private void validarCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Dados do cliente não informados.");
        }
        if (cliente.getNome() == null || cliente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório.");
        }
        if (cliente.getNome().matches(".*\\d.*")) {
            throw new IllegalArgumentException("O nome do cliente não deve conter números.");
        }
        if (cliente.getCpfCnpj() == null || cliente.getCpfCnpj().trim().isEmpty()) {
            throw new IllegalArgumentException("O CPF/CNPJ do cliente é obrigatório.");
        }
        String apenasDigitos = cliente.getCpfCnpj().replaceAll("\\D", "");
        if (apenasDigitos.length() != 11 && apenasDigitos.length() != 14) {
            throw new IllegalArgumentException("CPF deve conter 11 dígitos ou CNPJ 14 dígitos.");
        }
        cliente.setCpfCnpj(apenasDigitos);
    }
}
