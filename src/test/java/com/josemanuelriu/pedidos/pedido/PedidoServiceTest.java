package com.josemanuelriu.pedidos.pedido;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import com.josemanuelriu.pedidos.cliente.Cliente;
import com.josemanuelriu.pedidos.cliente.ClienteService;
import com.josemanuelriu.pedidos.producto.Producto;
import com.josemanuelriu.pedidos.producto.ProductoService;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;


@ExtendWith(MockitoExtension.class)
public class PedidoServiceTest {
    
    @Mock
    private ClienteService clienteService;

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private ProductoService productoService;

    @InjectMocks
    private PedidoService pedidoService;

    @Test
    void rechazaUnPedidoSinStock(){
        //Arrange
        Cliente cliente = new Cliente(1L, "Ana", "ana@example.com", "600000001");
        Producto producto = new Producto(1L, "Producto 1", new BigDecimal("19.99"), 1); //stock 1
        when(clienteService.ver(1L)).thenReturn(cliente);
        when(productoService.ver(1L)).thenReturn(producto);        
        PedidoRequest datos = new PedidoRequest(1L, List.of(new LineaPedidoRequest(1L, 5)));

        //Act
        ResponseStatusException error = assertThrows(ResponseStatusException.class, () -> {
            pedidoService.crear(datos);
        });

        //Assert
        assertEquals(HttpStatus.CONFLICT, error.getStatusCode());
        verify(pedidoRepository, never()).save(any());
    }

    @Test
    void descuentaElStockAlCrearUnPedido(){
        //Arrange
        Cliente cliente = new Cliente(1L, "Ana", "ana@example.com", "600000001");
        Producto producto = new Producto(1L, "Producto 1", new BigDecimal("19.99"), 10); //stock 10
        when(clienteService.ver(1L)).thenReturn(cliente);
        when(productoService.ver(1L)).thenReturn(producto);
        PedidoRequest datos = new PedidoRequest(1L, List.of(new LineaPedidoRequest(1L, 5)));

        //Act
        pedidoService.crear(datos);

        //Assert
        assertEquals(5, producto.getStock());
        verify(pedidoRepository).save(any());
    }
}
