package com.josemanuelriu.pedidos.pedido;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record PedidoRequest(
    @NotNull(message = "El cliente es obligatorio") Long clienteId,
    @NotEmpty(message = "El pedido debe tener al menos una línea") @Valid List<LineaPedidoRequest> lineas
) {
}