package com.barberflow.api.atendimento.service;

import com.barberflow.api.agendamento.entity.Agendamento;
import com.barberflow.api.agendamento.repository.AgendamentoRepository;
import com.barberflow.api.atendimento.dto.AtendimentoRequestDTO;
import com.barberflow.api.atendimento.dto.AtendimentoResponseDTO;
import com.barberflow.api.atendimento.entity.Atendimento;
import com.barberflow.api.atendimento.repository.AtendimentoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AtendimentoService {

    private final AtendimentoRepository atendimentoRepository;
    private final AgendamentoRepository agendamentoRepository;

    @Transactional
    public AtendimentoResponseDTO finalizarAtendimento(AtendimentoRequestDTO dto) {
        // 1. Busca o agendamento
        Agendamento agendamento = agendamentoRepository.findById(dto.agendamentoId())
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado."));

        // 2. Valida se já não foi concluído ou cancelado
        if (!"AGENDADO".equalsIgnoreCase(agendamento.getStatus())) {
            throw new IllegalArgumentException("Apenas agendamentos com status 'AGENDADO' podem ser finalizados.");
        }

        // 3. Atualiza o status do agendamento
        agendamento.setStatus("CONCLUIDO");
        agendamentoRepository.save(agendamento);

        // 4. Cria e salva o registro do caixa (Atendimento)
        Atendimento atendimento = new Atendimento();
        atendimento.setAgendamento(agendamento);
        atendimento.setValorFinal(dto.valorFinal());
        atendimento.setFormaPagamento(dto.formaPagamento()); // Ex: PIX, DINHEIRO, CARTAO

        return new AtendimentoResponseDTO(atendimentoRepository.save(atendimento));
    }

    public List<AtendimentoResponseDTO> listarHistorico() {
        return atendimentoRepository.findAll().stream()
                .map(AtendimentoResponseDTO::new)
                .toList();
    }
}