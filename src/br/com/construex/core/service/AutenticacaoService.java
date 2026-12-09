package br.com.construex.core.service;

import br.com.construex.core.model.Usuario;
import br.com.construex.core.repository.UsuarioRepository;
import java.sql.SQLException;
import java.util.Optional;

public class AutenticacaoService {

    private final UsuarioRepository usuarioRepository;

    public AutenticacaoService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public Usuario autenticar(String login, String senha) throws SQLException {
        if (login == null || login.trim().isEmpty() || senha == null || senha.trim().isEmpty()) {
            throw new IllegalArgumentException("Usuário e senha são obrigatórios.");
        }

        Optional<Usuario> usuarioOpt = usuarioRepository.autenticar(login.trim(), senha.trim());
        return usuarioOpt.orElseThrow(() -> new SecurityException("Usuário e/ou senha inválidos."));
    }

    /**
     * Substitui o bloqueio hardcoded por nomes ("paulo", "ana") da antiga TelaDashboard
     * por uma regra baseada no perfil de acesso do usuário.
     */
    public boolean podeAcessarCadastros(Usuario usuario) {
        return usuario != null && usuario.isGerente();
    }
}
