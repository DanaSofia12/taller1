package com.televentas;

public class Main {
    public static void main(String[] args) {
        Aplicacion televentasApp = new Aplicacion();
        televentasApp.iniciar();
    }
}

// Clase auxiliar solo para arrancar la simulación y mantener el Main limpio
class Aplicacion {
    public void iniciar() {
        System.out.println("Iniciando Sistema TeleVentas...");
        System.out.println("Sistema configurado y listo para recibir peticiones web.");
        // Aquí en un sistema real, se levantarían los controladores web (ej. con Spring Boot).
        // La arquitectura ya está preparada para ser inyectada y utilizada.
    }
}