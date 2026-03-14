package com.televentas.modelos;
import com.televentas.enums.TipoQueja;
import com.televentas.interfaces.INotificadorGerencia;
import java.util.Date;

public class Queja {
    private String idQueja;
    private Cliente cliente;
    private String codigoProducto;
    private String nombreProducto;
    private TipoQueja tipoQueja;
    private String descripcion;
    private String evidencia;
    private Date fecha;
    private String ordenCompraId;
    private String estado;

    public Queja(String idQueja, Cliente cliente, String codigoProducto, 
                 String nombreProducto, TipoQueja tipoQueja, String descripcion,
                 String evidencia, String ordenCompraId) {
        this.idQueja = idQueja;
        this.cliente = cliente;
        this.codigoProducto = codigoProducto;
        this.nombreProducto = nombreProducto;
        this.tipoQueja = tipoQueja;
        this.descripcion = descripcion;
        this.evidencia = evidencia;
        this.fecha = new Date();
        this.ordenCompraId = ordenCompraId;
        this.estado = "PENDIENTE";
    }

    public void remitirAGerencia(INotificadorGerencia notificador) {
        notificador.notificarQuejaInmediata(this);
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
    }

    public String getIdQueja() { return idQueja; }
    public Cliente getCliente() { return cliente; }
    public String getCodigoProducto() { return codigoProducto; }
    public String getNombreProducto() { return nombreProducto; }
    public TipoQueja getTipoQueja() { return tipoQueja; }
    public String getDescripcion() { return descripcion; }
    public String getEvidencia() { return evidencia; }
    public Date getFecha() { return fecha; }
    public String getOrdenCompraId() { return ordenCompraId; }
    public String getEstado() { return estado; }

    public String getDetallesCompletos() {
        return String.format(
            "=== DETALLES DE QUEJA ===\n" +
            "ID Queja: %s\n" +
            "Fecha: %s\n" +
            "Estado: %s\n" +
            "Cliente: %s (%s)\n" +
            "Código Producto: %s\n" +
            "Producto: %s\n" +
            "Tipo de Queja: %s - %s\n" +
            "Orden de Compra: %s\n" +
            "Descripción: %s\n" +
            "Evidencia: %s",
            idQueja, fecha, estado,
            cliente.getNombre(), cliente.getCorreo(),
            codigoProducto, nombreProducto,
            tipoQueja.name(), tipoQueja.getDescripcion(),
            ordenCompraId != null ? ordenCompraId : "N/A",
            descripcion, evidencia
        );
    }
}
