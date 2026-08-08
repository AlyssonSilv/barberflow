package com.barberflow.api.cliente.repository;

import com.barberflow.api.cliente.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    
    // O Spring gera o SQL automaticamente baseado no nome do método!
    // Equivalente a: SELECT * FROM clientes WHERE ativo = true
    List<Cliente> findAllByAtivoTrue();
}