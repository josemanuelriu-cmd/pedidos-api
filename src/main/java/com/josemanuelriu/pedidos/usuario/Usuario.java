package com.josemanuelriu.pedidos.usuario;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "usuarios")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El email es obligatorio")
    @Size(max = 150, message = "El email no puede pasar de 150 caracteres")
    @Email(message = "El email no es válido")
    private String email;

    @NotBlank(message = "El password es obligatorio")
    @Size(max = 100, message = "El password no puede pasar de 100 caracteres")
    private String password;

    @Enumerated(EnumType.STRING)
    private Rol rol;

    protected Usuario() {
    }

    public Usuario(Long id, String email, String password, Rol rol) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.rol = rol;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public Rol getRol() {
        return rol;
    }
}
