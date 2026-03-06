// EmpresaTransporte.java
package com.televentas.modelos;

public class EmpresaTransporte {
    private String idEmpresa;
    private String nombre;

    public EmpresaTransporte(String idEmpresa, String nombre) {
        this.idEmpresa = idEmpresa;
        this.nombre = nombre;
    }

    public void delegarEntrega(Envio envio) {
        envio.iniciarDespacho();
        System.out.println("Empresa " + nombre + " ha tomado el paquete.");
    }
}