package com.mapasprojeto.mapas.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TesteController {

    @GetMapping("/ping")
    public String testarApi() {
        return "API Mapa de Visitas ONLINE!";
    }
}