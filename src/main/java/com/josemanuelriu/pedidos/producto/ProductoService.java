package com.josemanuelriu.pedidos.producto;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;

    public ProductoService(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    public List<Producto> listar() {
        return productoRepository.findAll();
    }
    
    public Producto ver(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "No existe el producto " + id));
    }

    public Producto crear(Producto datos) {
        if (productoRepository.existsByNombre(datos.getNombre())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un producto con el nombre " + datos.getNombre());
        }
        Producto nuevo = new Producto(null, datos.getNombre(), datos.getPrecio(), datos.getStock());
        return productoRepository.save(nuevo);
    }

    public void borrar(Long id) {
        Producto producto = ver(id); // Verifica si el producto existe antes de borrarlo
        productoRepository.delete(producto);
    }

    public Producto modificar(Long id, Producto datos) {
        Producto producto = ver(id); // Verifica si el producto existe antes de modificarlo
        if (productoRepository.existsByNombreAndIdNot(datos.getNombre(), id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Ya existe un producto con el nombre " + datos.getNombre());
        }
        producto.actualizar(datos.getNombre(), datos.getPrecio(), datos.getStock());
        return productoRepository.save(producto);
    }
}
