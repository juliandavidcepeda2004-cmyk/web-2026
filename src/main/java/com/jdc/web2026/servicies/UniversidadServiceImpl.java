package com.jdc.web2026.servicies;

import com.jdc.web2026.entities.UniversidadEntity;
import com.jdc.web2026.repositories.UniversidadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UniversidadServiceImpl implements UniversidadService {

    @Autowired
    private UniversidadRepository universidadRepository;

    @Override
    public List<UniversidadEntity> findAll() {
        return universidadRepository.findAll();
    }

    @Override
    public UniversidadEntity findById(Integer id) {
        return universidadRepository.findById(id).orElse(null);
    }

    @Override
    public void save(UniversidadEntity universidad) {
        universidadRepository.save(universidad);
    }

    @Override
    public void delete(Integer id) {
        universidadRepository.deleteById(id);
    }

    @Override
    public List<UniversidadEntity> findByNombreStartingWith(String nombre) {
        return universidadRepository.findByNombreStartingWith(nombre);
    }
}