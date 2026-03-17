package com.mapasprojeto.mapas.controller;

import com.mapasprojeto.mapas.model.Visita;
import com.mapasprojeto.mapas.repository.VisitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/visitas")
@CrossOrigin(origins = "*")
public class VisitaController {

    @Autowired
    private VisitaRepository repository;

    // Rota para o painel do usuário para ver todas as visitas
    @GetMapping
    public List<Visita> listarTodas() {
        return repository.findAll();
    }

    // Rota para o app mobile registrar o check-in
    @PostMapping
    public Visita registrarCheckin(@RequestBody Visita visita) {
        // Pega a data e hora exata do servidor no momento do clique
        visita.setDataHora(LocalDateTime.now());

        return repository.save(visita);
    }
}