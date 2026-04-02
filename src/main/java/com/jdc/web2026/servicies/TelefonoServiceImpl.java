package com.jdc.web2026.servicies;

import com.jdc.web2026.entities.TelefonoEntity;
import com.jdc.web2026.repository.TelefonoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TelefonoServiceImpl implements TelefonoService{

    @Autowired
    private TelefonoRepository telefonoRepository;

    @Override
    @Transactional(readOnly = true)
    public List<TelefonoEntity> findAll(){
        return (List<TelefonoEntity>) telefonoRepository.findAll();
    }

    @Override
    @Transactional
    public TelefonoEntity findById(Long id){
        return telefonoRepository.findById(id).orElse(null);
    }

    @Override
    @Transactional
    public void save (TelefonoEntity telefono){
        telefonoRepository.save(telefono);
    }

    @Override
    @Transactional
    public void delete(Long id){
        telefonoRepository.deleteById(id);
    }
}