// AgenteDeposito.java
package com.televentas.modelos;
import java.util.UUID;

public class AgenteDeposito {
    private String idAgente;
    private String nombre;

    public AgenteDeposito(String idAgente, String nombre) {
        this.idAgente = idAgente;
        this.nombre = nombre;
    }

    public void empaquetarPedido(OrdenCompra orden) {
        orden.marcarComoEmpaquetada();
    }

    public Envio determinarLogistica(OrdenCompra orden, EmpresaTransporte transporte) {
        Envio nuevoEnvio = new Envio(UUID.randomUUID().toString(), orden, transporte);
        transporte.delegarEntrega(nuevoEnvio);
        return nuevoEnvio;
    }
}