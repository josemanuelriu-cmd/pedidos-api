package com.josemanuelriu.pedidos;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class ClienteController {
    
    @GetMapping("/clientes")
    public List<Cliente> listar() {
        return List.of(
            new Cliente(1L, "Juan Pérez", "juan.perez@example.com", "123456789"),
            new Cliente(2L, "María López", "maria.lopez@example.com", "987654321")
        );
    }
}