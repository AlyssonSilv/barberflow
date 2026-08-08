package com.barberflow.api.cliente.dto;

import com.barberflow.api.cliente.entity.Cliente;

public record ClienteResponseDTO(
        Long id,
        String nome,
        String telefone
) {
    public ClienteResponseDTO(Cliente cliente) {
        this(
                cliente.getId(),
                cliente.getNome(),
                cliente.getTelefone()
        );
    }
}