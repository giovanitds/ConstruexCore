package br.com.construex.core.model;

public class Usuario {
    private int id;
    private String usuario;
    private String senha;
    private String nomeCompleto;
    private String perfil;

    public Usuario() {
    }

    public Usuario(int id, String usuario, String nomeCompleto, String perfil) {
        this.id = id;
        this.usuario = usuario;
        this.nomeCompleto = nomeCompleto;
        this.perfil = perfil;
    }

    public boolean isGerente() {
        return "Gerente".equalsIgnoreCase(this.perfil);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
}