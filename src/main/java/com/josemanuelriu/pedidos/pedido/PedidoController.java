package com.josemanuelriu.pedidos.pedido;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Pedidos")
@RestController
public class PedidoController {
    
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping("/pedidos")
    public List<Pedido> listar() {
        return pedidoService.listar();
    }

    @GetMapping("/pedidos/{id}")
    public Pedido ver(@PathVariable Long id) {
        return pedidoService.ver(id);
    }

    @PostMapping("/pedidos")
    @ResponseStatus(HttpStatus.CREATED)
    public Pedido crear(@Valid @RequestBody PedidoRequest datos) {
        return pedidoService.crear(datos);
    }
}
