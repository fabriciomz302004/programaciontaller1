package com.itsqmet.repositorio;

import com.itsqmet.entidad.Mesero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MeseroRepositorio extends JpaRepository<Mesero, Long> {

    List<Mesero> findByNombreContainingIgnoreCase(String nombre);
    Optional<Mesero> findById(Long id);
}
