package com.josemanuelriu.pedidos.cliente;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Email;

@Entity
@Table(name = "clientes")
public class Cliente {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede pasar de 100 caracteres")
    private String nombre;

    @NotBlank(message = "El email es obligatorio")
    @Size(max = 150, message = "El email no puede pasar de 150 caracteres")
    @Email(message = "El email no es válido")
    private String email;

    @Size(max = 20, message = "El teléfono no puede pasar de 20 caracteres")
    private String telefono;

    protected Cliente() {
    }

    public Cliente(Long id, String nombre, String email, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void actualizar(String nombre, String email, String telefono) {
        this.nombre = nombre;
        this.email = email; 
        this.telefono = telefono;
    }
}
