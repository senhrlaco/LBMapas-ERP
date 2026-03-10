package com.mapasprojeto.mapas.controller;

import com.mapasprojeto.mapas.model.Usuario;
import com.mapasprojeto.mapas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioRepository repository;

    // Rota para cadastrar o dono ou o vendedor no sistema
    @PostMapping("/cadastrar")
    public Usuario cadastrar(@RequestBody Usuario usuario) {
        return repository.save(usuario);
    }

    // Nossa primeira rota simulando um Login
    @PostMapping("/login")
    public String fazerLogin(@RequestBody Usuario tentativaLogin) {

        // Vai no banco e procura se existe alguém com aquele email
        Usuario usuarioNoBanco = repository.findByEmail(tentativaLogin.getEmail());

        if (usuarioNoBanco == null) {
            return "Erro: Usuário não encontrado!";
        }

        if (usuarioNoBanco.getSenha().equals(tentativaLogin.getSenha())) {
            // Se a senha bater, devolve o Perfil (se é ADMIN ou VENDEDOR)
            return "Login efetuado com sucesso! Bem-vindo, " + usuarioNoBanco.getPerfil();
        } else {
            return "Erro: Senha incorreta!";
        }
    }
}