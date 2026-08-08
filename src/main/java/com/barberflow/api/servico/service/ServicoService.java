package com.barberflow.api.servico.service;

import com.barberflow.api.servico.dto.ServicoRequestDTO;
import com.barberflow.api.servico.dto.ServicoResponseDTO;
import com.barberflow.api.servico.entity.Servico;
import com.barberflow.api.servico.repository.ServicoRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicoService {

    private final ServicoRepository repository;

    @Transactional
    public ServicoResponseDTO cadastrar(ServicoRequestDTO dto) {
        Servico servico = new Servico();
        servico.setNome(dto.nome());
        servico.setPrecoPadrao(dto.precoPadrao());
        servico.setTempoMedioMinutos(dto.tempoMedioMinutos());
        
        servico = repository.save(servico);
        return new ServicoResponseDTO(servico);
    }

    public List<ServicoResponseDTO> listarTodos() {
        return repository.findAll().stream()
                .map(ServicoResponseDTO::new)
                .toList();
    }

    public ServicoResponseDTO buscarPorId(Long id) {
        Servico servico = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Serviço não encontrado"));
        return new ServicoResponseDTO(servico);
    }

    @Transactional
    public ServicoResponseDTO atualizar(Long id, ServicoRequestDTO dto) {
        Servico servico = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Serviço não encontrado"));

        servico.setNome(dto.nome());
        servico.setPrecoPadrao(dto.precoPadrao());
        servico.setTempoMedioMinutos(dto.tempoMedioMinutos());

        return new ServicoResponseDTO(repository.save(servico));
    }

    @Transactional
    public void inativar(Long id) {
        Servico servico = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Serviço não encontrado"));
        
        // Soft Delete: Apenas inativa, protegendo o histórico financeiro
        servico.setAtivo(false);
        repository.save(servico);
    }
}