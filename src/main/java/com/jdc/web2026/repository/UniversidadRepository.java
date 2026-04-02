package com.jdc.web2026.repositories;

import com.jdc.web2026.entities.UniversidadEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UniversidadRepository extends JpaRepository<UniversidadEntity, Integer> { // ← Long a Integer

    List<UniversidadEntity> findByNombreStartingWith(String nombre);

}