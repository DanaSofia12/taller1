package com.televentas;

import com.televentas.presentacion.AplicacionInteractiva;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciamos la aplicación
        AplicacionInteractiva app = new AplicacionInteractiva();
        
        // 2. Le pasamos el control
        app.iniciar();
    }
}