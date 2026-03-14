package com.televentas.enums;

public enum TipoQueja {
    PRODUCTO_DAÑADO("Producto llegó dañado"),
    PRODUCTO_INCORRECTO("Producto diferente al ordenado"),
    RETRASO_ENTREGA("Retraso en la entrega"),
    FALTA_STOCK("Producto sin stock承诺未兑现"),
    MAL_ATENCION("Mal atención al cliente"),
    FACTURACION_ERROR("Error en la facturación"),
    ENVIO_INCORRECTO("Envío a dirección equivocada"),
    OTRO("Otro motivo");

    private String descripcion;

    TipoQueja(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}
