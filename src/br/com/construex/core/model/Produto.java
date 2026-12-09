package br.com.construex.core.model;

public class Produto {
    public static final int LIMITE_ESTOQUE_BAIXO = 5;

    private int id;
    private String nome;
    private String fornecedor;
    private int quantidade;
    private double preco;

    public Produto() {
    }

    public Produto(String nome, String fornecedor, int quantidade, double preco) {
        this.nome = nome;
        this.fornecedor = fornecedor;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public Produto(int id, String nome, String fornecedor, int quantidade, double preco) {
        this.id = id;
        this.nome = nome;
        this.fornecedor = fornecedor;
        this.quantidade = quantidade;
        this.preco = preco;
    }

    public boolean precisaReposicao() {
        return this.quantidade < LIMITE_ESTOQUE_BAIXO;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getFornecedor() { return fornecedor; }
    public void setFornecedor(String fornecedor) { this.fornecedor = fornecedor; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    @Override
    public String toString() {
        return String.format("Produto{id=%d, nome='%s', qtd=%d, preco=R$ %.2f}", id, nome, quantidade, preco);
    }
}