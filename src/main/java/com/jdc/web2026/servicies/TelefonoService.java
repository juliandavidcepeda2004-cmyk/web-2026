package com.jdc.web2026.servicies;

import com.jdc.web2026.entities.TelefonoEntity;

import java.util.List;

public interface TelefonoService {
    public List<TelefonoEntity> findAll();

    public TelefonoEntity findById(Long id);

    public void save(TelefonoEntity telefono);

    public void delete (Long id);
}
