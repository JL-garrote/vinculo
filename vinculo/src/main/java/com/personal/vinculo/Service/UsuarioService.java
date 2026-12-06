package com.personal.vinculo.Service;

import com.personal.vinculo.Models.Usuarios;
import org.springframework.jdbc.core.JdbcTemplate;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class UsuarioService {

    private JdbcTemplate jdbc;

    public UsuarioService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public Optional<Usuarios> login (String email, String contrasena){
        List<Usuarios> lista = null;
        String sql = "Select * WHERE email = ? AND contrasena = ?";
        lista = jdbc.query(sql, this::rowUser, email, contrasena);
        return lista.stream().findFirst();
    }

    public void crear(Usuarios usuario) {
        String sql = "INSERT INTO usuarios (nombre, apellido, email, contrasena) VALUES (?, ?, ?, ?)";
        jdbc.update(sql, usuario.getNombre(), usuario.getApellido(), usuario.getEmail(), usuario.getContrasena());
    }

    private Usuarios rowUser(ResultSet rs, int rowNum) throws SQLException {
        Usuarios user = new Usuarios();
        user.setId(rs.getLong("id"));
        user.setNombre(rs.getString("nombre"));
        user.setApellido(rs.getString("apellido"));
        user.setEmail(rs.getString("email"));
        user.setContrasena(rs.getString("contrasena"));

        return user;
    }
}
