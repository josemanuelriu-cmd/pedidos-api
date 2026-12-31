package com.josemanuelriu.pedidos.usuario;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsuarioResponse crear(UsuarioRequest datos) {
        if (usuarioRepository.existsByEmail(datos.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un usuario con el email " + datos.email());
        }
        Usuario usuario = new Usuario(null, datos.email(), passwordEncoder.encode(datos.password()), datos.rol());
        
        Usuario guardado = usuarioRepository.save(usuario);

        return new UsuarioResponse(guardado.getId(), guardado.getEmail(), guardado.getRol());
    }
}
