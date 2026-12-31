package com.josemanuelriu.pedidos.pedido;

import org.junit.jupiter.api.Test;
import com.josemanuelriu.pedidos.cliente.Cliente;
import com.josemanuelriu.pedidos.producto.Producto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.math.BigDecimal;

public class PedidoTest {

    @Test
    void calcularElTotal() {
        // Implementar el test para calcular el total de un pedido
        Cliente cliente = new Cliente(1L, "Juan", "juan@test.es", "6012345678");
        Producto producto1 = new Producto(1L, "Producto 1", new BigDecimal("19.99"), 5);
        Producto producto2 = new Producto(2L, "Producto 2", new BigDecimal("9.99"), 3);
        Pedido pedido = new Pedido(cliente);

        pedido.anadirLinea(producto1, 2); // 2 * 19.99 = 39.98
        pedido.anadirLinea(producto2, 1); // 1 * 9.99 = 9.99

        assertEquals(new BigDecimal("49.97"), pedido.getTotal());
        assertEquals(2, pedido.getLineas().size());
    }    
}
