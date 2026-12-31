package com.josemanuelriu.pedidos.pedido;

import org.springframework.data.jpa.repository.JpaRepository;

public interface LineaPedidoRepository extends JpaRepository<LineaPedido, Long> {
    boolean existsByProductoId(Long productoId);
}
