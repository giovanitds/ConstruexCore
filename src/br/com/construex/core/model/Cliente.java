package br.com.construex.core.model;

public class Cliente {
    private int id;
    private String nome;
    private String cpfCnpj;
    private String endereco;

    public Cliente() {
    }

    public Cliente(String nome, String cpfCnpj, String endereco) {
        this.nome = nome;
        this.cpfCnpj = cpfCnpj;
        this.endereco = endereco;
    }

    public Cliente(int id, String nome, String cpfCnpj, String endereco) {
        this.id = id;
        this.nome = nome;
        this.cpfCnpj = cpfCnpj;
        this.endereco = endereco;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getCpfCnpj() { return cpfCnpj; }
    public void setCpfCnpj(String cpfCnpj) { this.cpfCnpj = cpfCnpj; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nome='" + nome + "', cpfCnpj='" + cpfCnpj + "'}";
    }
}