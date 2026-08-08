package com.barberflow.api.agendamento.service;

import com.barberflow.api.agendamento.dto.AgendamentoRequestDTO;
import com.barberflow.api.agendamento.dto.AgendamentoResponseDTO;
import com.barberflow.api.agendamento.entity.Agendamento;
import com.barberflow.api.agendamento.repository.AgendamentoRepository;
import com.barberflow.api.cliente.entity.Cliente;
import com.barberflow.api.cliente.repository.ClienteRepository;
import com.barberflow.api.servico.entity.Servico;
import com.barberflow.api.servico.repository.ServicoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;
    private final ClienteRepository clienteRepository;
    private final ServicoRepository servicoRepository;

    @Transactional
    public AgendamentoResponseDTO agendar(AgendamentoRequestDTO dto) {
        // 1. Busca as entidades relacionadas
        Cliente cliente = clienteRepository.findById(dto.clienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado."));
        
        Servico servico = servicoRepository.findById(dto.servicoId())
                .orElseThrow(() -> new EntityNotFoundException("Serviço não encontrado."));

        
        if (!cliente.getAtivo() || !servico.getAtivo()) {
            throw new IllegalArgumentException("Cliente ou Serviço inativos não podem ser agendados.");
        }

        // 2. Monta o objeto
        Agendamento agendamento = new Agendamento();
        agendamento.setCliente(cliente);
        agendamento.setServico(servico);
        agendamento.setDataHora(dto.dataHora());
        agendamento.setStatus("AGENDADO");

        // 3. Salva e converte para DTO
        return new AgendamentoResponseDTO(agendamentoRepository.save(agendamento));
    }

    public List<AgendamentoResponseDTO> listarTodos() {
        return agendamentoRepository.findAll().stream()
                .map(AgendamentoResponseDTO::new)
                .toList();
    }

    @Transactional
    public void cancelar(Long id) {
        Agendamento agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado."));
        
        
        if ("CANCELADO".equals(agendamento.getStatus())) {
            throw new IllegalArgumentException("Este agendamento já se encontra cancelado.");
        }
        if ("CONCLUIDO".equals(agendamento.getStatus())) {
            throw new IllegalArgumentException("Não é possível cancelar um agendamento já concluído.");
        }
        

        agendamento.setStatus("CANCELADO");
        agendamentoRepository.save(agendamento);
    }
}