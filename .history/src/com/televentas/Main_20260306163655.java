package com.televentas;

// Importamos la clase que ahora vive en el paquete presentacion
import com.televentas.presentacion.AplicacionInteractiva;

public class Main {
    public static void main(String[] args) {
        // 1. Instanciamos la aplicación
        AplicacionInteractiva app = new AplicacionInteractiva();
        
        // 2. Le pasamos el control
        app.iniciar();
    }
}