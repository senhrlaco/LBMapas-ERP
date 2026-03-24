package com.mapasprojeto.mapas.controller;

import com.mapasprojeto.mapas.model.Cliente;
import com.mapasprojeto.mapas.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clientes")
@CrossOrigin(origins = "*")
public class ClienteController {

    @Autowired
    private ClienteRepository repository;

    // Rota para listar todos os clientes
    @GetMapping
    public List<Cliente> listarTodos() {
        return repository.findAll();
    }

    // Rota para salvar um cliente novo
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
        novoCliente.setLatitude(-22.7856);
        novoCliente.setLongitude(-43.3115);

        return repository.save(novoCliente);
    }
}