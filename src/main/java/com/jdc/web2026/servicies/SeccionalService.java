package com.jdc.web2026.servicies;

import com.jdc.web2026.entities.SeccionalEntity;
import java.util.List;

public interface SeccionalService {

    public List<SeccionalEntity> findAll();

    public SeccionalEntity findById(Long id);

    public void save(SeccionalEntity seccional);

    public void delete(Long id);

    // ✅ corregido
    public List<SeccionalEntity> findByIdSeccionalGreaterThanEqual(Long id);
}