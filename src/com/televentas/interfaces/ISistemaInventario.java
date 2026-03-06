package com.televentas.interfaces;
import com.televentas.modelos.Producto;

public interface ISistemaInventario {
    Producto obtenerDetallesProducto(String codigo);
    void actualizarDisponibilidad(String codigo, int cantidadReservada);
}