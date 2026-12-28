package com.josemanuelriu.pedidos;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;

@Service
public class ClienteService {

    private List<Cliente> clientes = new ArrayList<>(List.of(
        new Cliente(1L, "Juan Pérez", "juan.perez@example.com", "123456789")        
    ));
    
    public List<Cliente> listar() {
        return clientes;
    }

    public Cliente ver(Long id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId().equals(id)) {
                return cliente;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el cliente " + id);
    }
    public Cliente crear(Cliente datos) {
        Long id = clientes.size() + 1L;
        Cliente nuevo = new Cliente(id, datos.getNombre(), datos.getEmail(), datos.getTelefono());
        clientes.add(nuevo);
        return nuevo;
    }
    
}
