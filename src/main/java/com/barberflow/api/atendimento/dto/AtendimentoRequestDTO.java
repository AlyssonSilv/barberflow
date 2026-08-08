package com.barberflow.api.atendimento.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

import java.math.BigDecimal;

public record AtendimentoRequestDTO(
        @NotNull(message = "O ID do agendamento é obrigatório.")
        Long agendamentoId,

        @NotNull(message = "O valor final é obrigatório.")
        @PositiveOrZero(message = "O valor não pode ser negativo.")
        BigDecimal valorFinal,

        @NotBlank(message = "A forma de pagamento é obrigatória.")
        String formaPagamento
) {
}