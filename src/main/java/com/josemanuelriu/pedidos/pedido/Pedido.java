package com.josemanuelriu.pedidos.pedido;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.josemanuelriu.pedidos.cliente.Cliente;
import com.josemanuelriu.pedidos.producto.Producto;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    private LocalDateTime fecha;
    private BigDecimal total;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<LineaPedido> lineas = new ArrayList<>();

    protected Pedido() {
    }

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        this.fecha = LocalDateTime.now();
        this.total = BigDecimal.ZERO;
    }

    public void anadirLinea(Producto producto, Integer cantidad) {
        LineaPedido linea = new LineaPedido(this, producto, cantidad);
        lineas.add(linea);
        total = total.add(linea.getSubtotal());
    }

    // getters de id, cliente, fecha, total y lineas
    public Long getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public List<LineaPedido> getLineas() {
        return lineas;
    }
}