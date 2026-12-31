package com.josemanuelriu.pedidos.producto;

import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import java.util.List;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "Productos")
@RestController
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/productos")
    public List<Producto> listar() {
        return productoService.listar();
    }
    
    @GetMapping("/productos/{id}")
    public Producto ver(@PathVariable Long id) {
        return productoService.ver(id);
    }
    
    @PostMapping("/productos")
    @ResponseStatus(HttpStatus.CREATED)
    public Producto crear(@Valid @RequestBody Producto datos) {
        return productoService.crear(datos);
    }
    
    @PutMapping("/productos/{id}")
    public Producto modificar(@PathVariable Long id, @Valid @RequestBody Producto datos) {
        return productoService.modificar(id, datos);
    }

    @DeleteMapping("/productos/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void borrar(@PathVariable Long id) {
        productoService.borrar(id);
    }
}
