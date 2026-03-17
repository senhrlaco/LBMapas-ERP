package com.mapasprojeto.mapas.repository;

import com.mapasprojeto.mapas.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Criação de comando SQL
    Usuario findByEmail(String email);
}