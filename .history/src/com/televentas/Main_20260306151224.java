package com.televentas;

public class Main {
    public static void main(String[] args) {
        Aplicacion televentasApp = new Aplicacion();
        televentasApp.iniciar();
    }
}

class Aplicacion {
    public void iniciar() {
        System.out.println("Iniciando Sistema TeleVentas...");
        System.out.println("Sistema configurado y listo para recibir peticiones web.");
    }
}