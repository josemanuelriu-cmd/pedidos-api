package com.josemanuelriu.pedidos.cliente;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.josemanuelriu.pedidos.pedido.PedidoRepository;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;
    private final PedidoRepository pedidoRepository;

    public ClienteService(ClienteRepository clienteRepository, PedidoRepository pedidoRepository) {
        this.clienteRepository = clienteRepository;
        this.pedidoRepository = pedidoRepository;
    }

    public List<Cliente> listar() {
        return clienteRepository.findAll();
    }

    public Cliente ver(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el cliente " + id));
    }

    public Cliente crear(Cliente datos) {
        if (clienteRepository.existsByEmail(datos.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con el email " + datos.getEmail());
        }
        Cliente nuevo = new Cliente(null, datos.getNombre(), datos.getEmail(), datos.getTelefono());
        return clienteRepository.save(nuevo);
    }

    public void borrar(Long id) {
        Cliente cliente = ver(id); // Verifica si el cliente existe antes de borrarlo
        if (pedidoRepository.existsByClienteId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "No se puede borrar el cliente " + cliente.getNombre() + " porque tiene pedidos asociados");
        }
        clienteRepository.delete(cliente);
    }

    public Cliente modificar(Long id, Cliente datos) {
        Cliente cliente= ver(id); // Verifica si el cliente existe antes de modificarlo
       if (clienteRepository.existsByEmailAndIdNot(datos.getEmail(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un cliente con el email " + datos.getEmail());
        }
        cliente.actualizar(datos.getNombre(), datos.getEmail(), datos.getTelefono());
        return clienteRepository.save(cliente);
    }
}