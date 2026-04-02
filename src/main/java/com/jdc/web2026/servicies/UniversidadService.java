package com.jdc.web2026.servicies;

import com.jdc.web2026.entities.UniversidadEntity;
import java.util.List;

public interface UniversidadService {

    public List<UniversidadEntity> findAll();

    public UniversidadEntity findById(Integer id);

    public void save(UniversidadEntity universidad);

    public void delete(Integer id);

    public List<UniversidadEntity> findByNombreStartingWith(String nombre);
}
