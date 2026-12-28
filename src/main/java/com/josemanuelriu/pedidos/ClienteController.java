package com.josemanuelriu.pedidos;

import java.util.List;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
public class ClienteController {

    private List<Cliente> clientes = List.of(
        new Cliente(1L, "Juan Pérez", "juan.perez@example.com", "123456789"),
        new Cliente(2L, "María López", "maria.lopez@example.com", "987654321")
    );

    @GetMapping("/clientes")
    public List<Cliente> listar() {
        return clientes;
    }
   
    @GetMapping("/clientes/{id}")
    public Cliente ver(@PathVariable Long id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId().equals(id)) {
                return cliente;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el cliente " + id);
    }
}
