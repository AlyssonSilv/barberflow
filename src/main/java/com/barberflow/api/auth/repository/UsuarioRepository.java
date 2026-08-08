package com.barberflow.api.auth.repository;

import com.barberflow.api.auth.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // O Spring Security usa a interface UserDetails para tratar a autenticação
    UserDetails findByEmail(String email);
}