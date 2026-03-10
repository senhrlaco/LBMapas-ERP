package com.mapasprojeto.mapas.controller;

import com.mapasprojeto.mapas.model.Cliente;
import com.mapasprojeto.mapas.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    // Rota para LISTAR todos os clientes (O mobile vai usar para desenhar o mapa)
    @GetMapping
    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    // Rota para salvar um cliente novo (O mobile vai usar no check-in)
    @PostMapping
    public Cliente salvar(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    // Rota para testar no navegador
    @GetMapping("/criar-teste")
    public Cliente criarTeste() {
        Cliente novoCliente = new Cliente();
        novoCliente.setNomeEmpresa("Borracharia do Brabo - Caxias");
        novoCliente.setStatus("Satisfeito");
        // Coordenadas reais de Duque de Caxias!
        novoCliente.setLatitude(-22.7856);
        novoCliente.setLongitude(-43.3115);

        return repository.save(novoCliente); // Salva no banco H2 e devolve o resultado
    }
}