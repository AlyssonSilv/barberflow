package com.barberflow.api.servico.dto;

import com.barberflow.api.servico.entity.Servico;
import java.math.BigDecimal;

public record ServicoResponseDTO(
        Long id,
        String nome,
        BigDecimal precoPadrao,
        Integer tempoMedioMinutos
) {
    // Construtor prático para converter a Entidade no DTO automaticamente
    public ServicoResponseDTO(Servico servico) {
        this(
                servico.getId(),
                servico.getNome(),
                servico.getPrecoPadrao(),
                servico.getTempoMedioMinutos()
        );
    }
}