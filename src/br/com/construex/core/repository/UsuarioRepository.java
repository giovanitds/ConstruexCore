package br.com.construex.core.repository;

import br.com.construex.core.model.Usuario;
import java.sql.SQLException;
import java.util.Optional;

public interface UsuarioRepository {
    Optional<Usuario> autenticar(String usuario, String senha) throws SQLException;
}