package com.academia.controller;

import com.academia.model.Plano;
import com.academia.service.PlanoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/planos")
public class PlanoController {

    private final PlanoService planoService;

    public PlanoController(PlanoService planoService) {
        this.planoService = planoService;
    }

    @GetMapping
    public List<Plano> listarPlanos() {
        return planoService.listarPlanos();
    }

    @PostMapping
    public Plano criarPlano(@RequestBody Plano plano) {
        return planoService.salvarPlano(plano);
    }
}
