package com.televentas.modelos;
import com.televentas.interfaces.INotificadorGerencia;
import com.televentas.interfaces.IProcesadorPago;
import java.util.UUID;

public class Cliente {
    private String idCliente;
    private String nombre;
    private String correo;
    private boolean suscritoCatalogo;

    public Cliente(String idCliente, String nombre, String correo) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.correo = correo;
        this.suscritoCatalogo = false;
    }

    public void suscribirseCatalogo() {
        this.suscritoCatalogo = true;
    }

    public OrdenCompra crearOrden(IProcesadorPago metodoPago) {
        return new OrdenCompra(UUID.randomUUID().toString(), metodoPago);
    }

    public Queja presentarQueja(String motivo, INotificadorGerencia notificador) {
        Queja nuevaQueja = new Queja(UUID.randomUUID().toString(), this, motivo);
        nuevaQueja.remitirAGerencia(notificador);
        return nuevaQueja;
    }
    
    public String getNombre() { return nombre; }
}