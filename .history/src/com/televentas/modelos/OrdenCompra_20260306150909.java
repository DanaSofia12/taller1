package com.televentas.modelos;

import com.televentas.enums.EstadoOrden;
import com.televentas.interfaces.IProcesadorPago;
import com.televentas.interfaces.ISistemaInventario;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class OrdenCompra {
    private String idOrden;
    private Date fechaCreacion;
    private EstadoOrden estado;
    private List<ItemOrden> items;
    private IProcesadorPago metodoPago;

    public OrdenCompra(String idOrden, IProcesadorPago metodoPago) {
        this.idOrden = idOrden;
        this.fechaCreacion = new Date();
        this.estado = EstadoOrden.PENDIENTE;
        this.items = new ArrayList<>();
        this.metodoPago = metodoPago;
    }

    public void agregarItem(Producto producto, int cantidad) {
        this.items.add(new ItemOrden(producto, cantidad));
    }

    public double calcularTotal() {
        return items.stream()
                    .mapToDouble(ItemOrden::calcularSubtotal)
                    .sum();
    }

    public void confirmar(ISistemaInventario inventario) {
        double total = calcularTotal();
        if (metodoPago.procesarPago(total)) {
            this.estado = EstadoOrden.CONFIRMADA;
            // Descontar del inventario
            for (ItemOrden item : items) {
                inventario.actualizarDisponibilidad(item.getProducto().getCodigo(), item.getCantidad());
            }
        }
    }

    public void cancelar() {
        this.estado = EstadoOrden.CANCELADA;
    }

    public void marcarComoEmpaquetada() {
        if (this.estado == EstadoOrden.CONFIRMADA) {
            this.estado = EstadoOrden.EMPAQUETADA;
        }
    }
}