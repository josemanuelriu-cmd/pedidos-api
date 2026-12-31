package com.josemanuelriu.pedidos.seguridad;

import com.josemanuelriu.pedidos.usuario.Usuario;
import com.josemanuelriu.pedidos.usuario.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    private final TokenService tokenService;
    private final UsuarioRepository usuarioRepository;
    private final AuthenticationManager authenticationManager;

    public LoginController(TokenService tokenService, UsuarioRepository usuarioRepository, AuthenticationManager authenticationManager) {
        this.tokenService = tokenService;
        this.usuarioRepository = usuarioRepository;
        this.authenticationManager = authenticationManager;
    }

    @PostMapping("/login")
    public LoginResponse login(@Valid @RequestBody LoginRequest datos) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(datos.email(), datos.password()));
       
        Usuario usuario = usuarioRepository.findByEmail(datos.email()).orElseThrow();
        
        return new LoginResponse(tokenService.crear(usuario));
    }
}
