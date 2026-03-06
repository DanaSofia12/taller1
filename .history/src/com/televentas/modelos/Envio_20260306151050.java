// Envio.java
package com.televentas.modelos;

public class Envio {
    private String idRastreo;
    private OrdenCompra orden;
    private EmpresaTransporte transportista;

    public Envio(String idRastreo, OrdenCompra orden, EmpresaTransporte transportista) {
        this.idRastreo = idRastreo;
        this.orden = orden;
        this.transportista = transportista;
    }

    public void iniciarDespacho() {
        System.out.println("Despacho iniciado para el rastreo: " + idRastreo);
    }
}