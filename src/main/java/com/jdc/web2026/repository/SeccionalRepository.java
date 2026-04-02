package com.jdc.web2026.repositories;

import com.jdc.web2026.entities.SeccionalEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SeccionalRepository extends JpaRepository<SeccionalEntity, Long> {

    List<SeccionalEntity> findByIdSeccionalGreaterThanEqual(Long id);

}