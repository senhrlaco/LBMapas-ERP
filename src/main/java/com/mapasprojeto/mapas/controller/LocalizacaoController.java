package com.mapasprojeto.mapas.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/localizacao")
public class LocalizacaoController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    @PostMapping("/enviar")
    public void receberLocalizacao(@RequestBody Map<String, Double> coordenadas) {

        System.out.println("GPS Recebido: Lat " + coordenadas.get("latitude") +
                " | Lng " + coordenadas.get("longitude"));

        messagingTemplate.convertAndSend("/topic/localizacao", coordenadas);
    }
}