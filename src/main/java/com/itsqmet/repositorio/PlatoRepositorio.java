package com.itsqmet.repositorio;

import com.itsqmet.entidad.Mesero;
import com.itsqmet.entidad.Plato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
@Repository
public interface PlatoRepositorio extends JpaRepository<Plato, Long> {
    List<Plato> findByNombreContainingIgnoreCase(String nombre);
    Optional<Plato> findById(Long id);
}
