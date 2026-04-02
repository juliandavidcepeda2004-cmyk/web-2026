package com.jdc.web2026.repositories;

import com.jdc.web2026.entities.RectorEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RectorRepository extends JpaRepository<RectorEntity, Long> {

    List<RectorEntity> findByTipo(String tipo);

}