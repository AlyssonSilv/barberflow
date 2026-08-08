package com.barberflow.api.atendimento.controller;

import com.barberflow.api.atendimento.dto.AtendimentoRequestDTO;
import com.barberflow.api.atendimento.dto.AtendimentoResponseDTO;
import com.barberflow.api.atendimento.service.AtendimentoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/atendimentos")
@RequiredArgsConstructor
public class AtendimentoController {

    private final AtendimentoService service;

    @PostMapping
    public ResponseEntity<AtendimentoResponseDTO> finalizarAtendimento(@RequestBody @Valid AtendimentoRequestDTO dto) {
        AtendimentoResponseDTO response = service.finalizarAtendimento(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<AtendimentoResponseDTO>> listarHistorico() {
        return ResponseEntity.ok(service.listarHistorico());
    }
}