package br.com.construex.core.service;

import br.com.construex.core.model.Produto;
import br.com.construex.core.repository.ProdutoRepository;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    /**
     * Regra de negócio extraída da antiga TelaCadastro:
     * Se o produto já existir pelo nome, soma a quantidade ao estoque atual e atualiza o preço.
     * Caso contrário, insere um novo registro.
     */
    public String cadastrarOuSomarEstoque(Produto produto) throws SQLException {
        validarProduto(produto);

        Optional<Produto> existente = produtoRepository.buscarPorNome(produto.getNome().trim());
        if (existente.isPresent()) {
            Produto p = existente.get();
            produtoRepository.somarEstoqueEAtualizarPreco(p.getId(), produto.getQuantidade(), produto.getPreco());
            return "Produto já existente. Estoque atualizado!";
        } else {
            produtoRepository.salvar(produto);
            return "Produto cadastrado com sucesso!";
        }
    }

    public void atualizar(Produto produto) throws SQLException {
        if (produto.getId() <= 0) {
            throw new IllegalArgumentException("ID do produto inválido para atualização.");
        }
        validarProduto(produto);
        produtoRepository.atualizar(produto);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID do produto inválido para exclusão.");
        }
        produtoRepository.excluir(id);
    }

    public List<Produto> pesquisar(String termo) throws SQLException {
        return produtoRepository.pesquisar(termo);
    }

    public Optional<Produto> buscarPorNome(String nome) throws SQLException {
        return produtoRepository.buscarPorNome(nome);
    }

    private void validarProduto(Produto produto) {
        if (produto == null) {
            throw new IllegalArgumentException("Dados do produto não informados.");
        }
        if (produto.getNome() == null || produto.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
        if (produto.getQuantidade() < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        if (produto.getPreco() <= 0) {
            throw new IllegalArgumentException("O preço unitário deve ser maior que zero.");
        }
    }
}
