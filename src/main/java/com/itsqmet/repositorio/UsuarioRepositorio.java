package com.itsqmet.repositorio;

import com.itsqmet.entidad.Plato;
import com.itsqmet.entidad.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepositorio extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);

    List<Usuario> findByNombreContainingIgnoreCase(String buscarUsuario);
}
