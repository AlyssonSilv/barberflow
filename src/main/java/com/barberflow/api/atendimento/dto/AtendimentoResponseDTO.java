package com.barberflow.api.atendimento.dto;

import com.barberflow.api.atendimento.entity.Atendimento;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record AtendimentoResponseDTO(
        Long id,
        Long agendamentoId,
        String clienteNome,
        String servicoNome,
        BigDecimal valorFinal,
        String formaPagamento,
        LocalDateTime dataHoraFinalizacao
) {
    public AtendimentoResponseDTO(Atendimento atendimento) {
        this(
                atendimento.getId(),
                atendimento.getAgendamento().getId(),
                atendimento.getAgendamento().getCliente().getNome(),
                atendimento.getAgendamento().getServico().getNome(),
                atendimento.getValorFinal(),
                atendimento.getFormaPagamento(),
                atendimento.getCriadoEm()
        );
    }
}