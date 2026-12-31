package com.josemanuelriu.pedidos.pedido;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import com.josemanuelriu.pedidos.cliente.Cliente;
import com.josemanuelriu.pedidos.producto.Producto;
import org.springframework.transaction.annotation.Transactional;
import com.josemanuelriu.pedidos.cliente.ClienteService;
import com.josemanuelriu.pedidos.producto.ProductoService;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ClienteService clienteService;
    private final ProductoService productoService;

    public PedidoService(PedidoRepository pedidoRepository, ClienteService clienteService, ProductoService productoService) {
        this.pedidoRepository = pedidoRepository;
        this.clienteService = clienteService;
        this.productoService = productoService;
    }
    
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    public Pedido ver(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el pedido " + id));
    }

    @Transactional
    public Pedido crear(PedidoRequest datos) {
        Cliente cliente = clienteService.ver(datos.clienteId());
        Pedido pedido = new Pedido(cliente);

        for (LineaPedidoRequest linea : datos.lineas()) {
            Producto producto = productoService.ver(linea.productoId());
            if (producto.getStock() < linea.cantidad()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "No hay suficiente stock para el producto " + producto.getNombre());
            }                            
            pedido.anadirLinea(producto, linea.cantidad());
            producto.descontarStock(linea.cantidad());            
        }

        return pedidoRepository.save(pedido);
    }
}
