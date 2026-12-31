package com.josemanuelriu.pedidos.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UsuarioRequest(
    @NotBlank(message = "El email es obligatorio") @Email String email, 
    @NotBlank(message = "La contraseña es obligatoria") @Size(min = 8, max = 72) String password,
    @NotNull(message = "El rol es obligatorio") Rol rol
) {
    
}
