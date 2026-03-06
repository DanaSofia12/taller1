package com.televentas.modelos;

public class Producto {
    private String codigo;
    private String descripcion;
    private double precio;
    private int cantidadDisponible;

    public Producto(String codigo, String descripcion, double precio, int cantidadDisponible) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    public String getDetalles() {
        return String.format("[%s] %s - $%.2f (Stock: %d)", codigo, descripcion, precio, cantidadDisponible);
    }

    public void reducirStock(int cantidad) {
        if (this.cantidadDisponible >= cantidad) {
            this.cantidadDisponible -= cantidad;
        } else {
            throw new IllegalArgumentException("Stock insuficiente para el producto: " + codigo);
        }
    }

    public double getPrecio() { return precio; }
    public String getCodigo() { return codigo; }
    public int getCantidadDisponible() { return cantidadDisponible; }
}