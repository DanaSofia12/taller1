package com.televentas.infraestructura;
import com.televentas.interfaces.IProcesadorPago;

public class PagoTarjetaCredito implements IProcesadorPago {
    private String numeroTarjeta;
    private String titular;

    public PagoTarjetaCredito(String numeroTarjeta, String titular) {
        this.numeroTarjeta = numeroTarjeta;
        this.titular = titular;
    }

    @Override
    public boolean procesarPago(double monto) {
        // Aquí iría la conexión real con la pasarela de pagos (Stripe, PayPal, etc.)
        System.out.println("Procesando pago de $" + monto + " a la tarjeta de " + titular);
        return true; // Asumimos pago exitoso
    }
}