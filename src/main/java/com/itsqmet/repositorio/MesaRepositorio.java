package com.itsqmet.repositorio;

import com.itsqmet.entidad.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MesaRepositorio extends JpaRepository<Mesa, Long> {
    Optional<Mesa> findById(Long id);
}
