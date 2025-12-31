package com.academia.service;

import com.academia.model.Plano;
import com.academia.repository.PlanoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanoService {

    private final PlanoRepository planoRepository;

    public PlanoService(PlanoRepository planoRepository) {
        this.planoRepository = planoRepository;
    }

    public List<Plano> listarPlanos() {
        return planoRepository.findAll();
    }

    public Plano salvarPlano(Plano plano) {
        return planoRepository.save(plano);
    }
}
