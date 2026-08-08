package com.barberflow.api.servico.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record ServicoRequestDTO(
        @NotBlank(message = "O nome do serviço é obrigatório.")
        String nome,

        @NotNull(message = "O preço é obrigatório.")
        @Positive(message = "O preço deve ser maior que zero.")
        BigDecimal precoPadrao,

        @NotNull(message = "O tempo médio é obrigatório.")
        @Positive(message = "O tempo médio deve ser maior que zero.")
        Integer tempoMedioMinutos
) {
}