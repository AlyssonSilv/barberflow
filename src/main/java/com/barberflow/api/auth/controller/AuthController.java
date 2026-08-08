package com.barberflow.api.auth.controller;

import com.barberflow.api.auth.dto.LoginRequestDTO;
import com.barberflow.api.auth.dto.RegistroUsuarioDTO;
import com.barberflow.api.auth.dto.TokenResponseDTO;
import com.barberflow.api.auth.entity.Usuario;
import com.barberflow.api.auth.repository.UsuarioRepository;
import com.barberflow.api.infra.security.TokenService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager manager;
    private final TokenService tokenService;
    private final UsuarioRepository repository;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/login")
    public ResponseEntity<TokenResponseDTO> efetuarLogin(@RequestBody @Valid LoginRequestDTO dto) {
        var authenticationToken = new UsernamePasswordAuthenticationToken(dto.email(), dto.senha());
        var authentication = manager.authenticate(authenticationToken);
        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());
        
        return ResponseEntity.ok(new TokenResponseDTO(tokenJWT));
    }

    @PostMapping("/registrar")
    public ResponseEntity<Void> registrar(@RequestBody @Valid RegistroUsuarioDTO dto) {
        // Verifica se o e-mail já existe no banco para não duplicar
        if (repository.findByEmail(dto.email()) != null) {
            return ResponseEntity.badRequest().build(); // Retorna 400 Bad Request
        }

        Usuario novoUsuario = new Usuario();
        novoUsuario.setNome(dto.nome());
        novoUsuario.setEmail(dto.email());
        
        // A mágica acontece aqui: criptografa a senha antes de setar na entidade
        novoUsuario.setSenha(passwordEncoder.encode(dto.senha()));

        repository.save(novoUsuario);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
}