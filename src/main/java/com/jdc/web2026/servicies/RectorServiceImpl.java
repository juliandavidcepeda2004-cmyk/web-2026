package com.jdc.web2026.servicies;

import com.jdc.web2026.entities.RectorEntity;
import com.jdc.web2026.repositories.RectorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RectorServiceImpl implements RectorService {

    @Autowired
    private RectorRepository rectorRepository;

    @Override
    public List<RectorEntity> findAll() {
        return rectorRepository.findAll();
    }

    @Override
    public RectorEntity findById(Long id) {
        return rectorRepository.findById(id).orElse(null);
    }

    @Override
    public void save(RectorEntity rector) {
        rectorRepository.save(rector);
    }

    @Override
    public void delete(Long id) {
        rectorRepository.deleteById(id);
    }

    @Override
    public List<RectorEntity> findByTipo(String tipo) {
        return rectorRepository.findByTipo(tipo);
    }
}