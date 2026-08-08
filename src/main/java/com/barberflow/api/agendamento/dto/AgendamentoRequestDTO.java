package com.barberflow.api.agendamento.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record AgendamentoRequestDTO(
        @NotNull(message = "O ID do cliente é obrigatório.")
        Long clienteId,

        @NotNull(message = "O ID do serviço é obrigatório.")
        Long servicoId,

        @NotNull(message = "A data e hora são obrigatórias.")
        @Future(message = "A data e hora do agendamento devem ser no futuro.")
        LocalDateTime dataHora
) {
}