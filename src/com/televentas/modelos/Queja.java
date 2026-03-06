package com.televentas.modelos;
import com.televentas.interfaces.INotificadorGerencia;
import java.util.Date;

public class Queja {
    private String idQueja;
    private Cliente cliente;
    private String descripcion;
    private Date fecha;

    public Queja(String idQueja, Cliente cliente, String descripcion) {
        this.idQueja = idQueja;
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.fecha = new Date();
    }

    public void remitirAGerencia(INotificadorGerencia notificador) {
        notificador.notificarQuejaInmediata(this);
    }
    
    public String getDescripcion() { return descripcion; }
    public Cliente getCliente() { return cliente; }
}