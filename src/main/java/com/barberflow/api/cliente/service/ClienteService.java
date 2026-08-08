package com.barberflow.api.cliente.service;

import com.barberflow.api.cliente.dto.ClienteRequestDTO;
import com.barberflow.api.cliente.dto.ClienteResponseDTO;
import com.barberflow.api.cliente.entity.Cliente;
import com.barberflow.api.cliente.repository.ClienteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository repository;

    @Transactional
    public ClienteResponseDTO cadastrar(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNome(dto.nome());
        cliente.setTelefone(dto.telefone());
        
        // Garante que o cliente nasça ativo
        cliente.setAtivo(true); 

        return new ClienteResponseDTO(repository.save(cliente));
    }

    public List<ClienteResponseDTO> listarAtivos() {
        return repository.findAllByAtivoTrue().stream()
                .map(ClienteResponseDTO::new)
                .toList();
    }

    public ClienteResponseDTO buscarPorId(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
        return new ClienteResponseDTO(cliente);
    }

    @Transactional
    public ClienteResponseDTO atualizar(Long id, ClienteRequestDTO dto) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        cliente.setNome(dto.nome());
        cliente.setTelefone(dto.telefone());

        return new ClienteResponseDTO(repository.save(cliente));
    }

    @Transactional
    public void inativar(Long id) {
        Cliente cliente = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
        
        cliente.setAtivo(false);
        repository.save(cliente);
    }
}