package com.barberflow.api.servico.repository;

import com.barberflow.api.servico.entity.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Long> {
    // Não é necessário escrever nada aqui! 
    // O JpaRepository já nos dá métodos como save(), findAll(), findById(), etc.
}