package br.com.construex.core.dao;

import br.com.construex.core.config.ConnectionFactory;
import br.com.construex.core.model.Usuario;
import br.com.construex.core.repository.UsuarioRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class UsuarioDAO implements UsuarioRepository {

    @Override
    public Optional<Usuario> autenticar(String usuario, String senha) throws SQLException {
        String sql = "SELECT id_usuario, usuario, nome_completo, perfil FROM usuarios WHERE usuario = ? AND senha = ?";

        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, usuario);
            pst.setString(2, senha);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario(
                            rs.getInt("id_usuario"),
                            rs.getString("usuario"),
                            rs.getString("nome_completo"),
                            rs.getString("perfil")
                    );
                    return Optional.of(u);
                }
            }
        }
        return Optional.empty();
    }
}