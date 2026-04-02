package com.jdc.web2026.servicies;

import com.jdc.web2026.entities.SeccionalEntity;
import com.jdc.web2026.repositories.SeccionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SeccionalServiceImpl implements SeccionalService {

    @Autowired
    private SeccionalRepository seccionalRepository;

    @Override
    public List<SeccionalEntity> findAll() {
        return seccionalRepository.findAll();
    }

    @Override
    public SeccionalEntity findById(Long id) {
        return seccionalRepository.findById(id).orElse(null);
    }

    @Override
    public void save(SeccionalEntity seccional) {
        seccionalRepository.save(seccional);
    }

    @Override
    public void delete(Long id) {
        seccionalRepository.deleteById(id);
    }

    // ✅ corregido
    @Override
    public List<SeccionalEntity> findByIdSeccionalGreaterThanEqual(Long id) {
        return seccionalRepository.findByIdSeccionalGreaterThanEqual(id);
    }
}