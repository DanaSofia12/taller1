package com.televentas;

import com.televentas.enums.EstadoOrden;
import com.televentas.infraestructura.PagoTarjetaCredito;
import com.televentas.interfaces.INotificadorGerencia;
import com.televentas.interfaces.ISistemaInventario;
import com.televentas.modelos.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        AplicacionInteractiva app = new AplicacionInteractiva();
        app.iniciar();
    }
}

class AplicacionInteractiva {
    private Scanner scanner;
    private List<Producto> baseDatosProductos;
    private Cliente clienteActual;
    private OrdenCompra ordenActual;
    private ISistemaInventario inventarioReal;
    private INotificadorGerencia notificadorReal;

    public AplicacionInteractiva() {
        this.scanner = new Scanner(System.in);
        this.baseDatosProductos = new ArrayList<>();
        inicializarDatos();
    }

    // --- CONFIGURACIÓN INICIAL (Nuestra "Base de Datos" temporal) ---
    private void inicializarDatos() {
        baseDatosProductos.add(new Producto("P001", "Teclado Mecánico RGB", 85.00, 10));
        baseDatosProductos.add(new Producto("P002", "Mouse Inalámbrico", 25.50, 50));
        baseDatosProductos.add(new Producto("P003", "Monitor 24 pulgadas", 150.00, 5));
        baseDatosProductos.add(new Producto("P004", "Silla Ergonómica", 200.00, 2));

        // Asumimos que el usuario ya hizo "Login"
        clienteActual = new Cliente("CLI-999", "Dana", "dana@dev.com");

        // Implementación real del inventario en memoria
        inventarioReal = new ISistemaInventario() {
            @Override
            public Producto obtenerDetallesProducto(String codigo) {
                return baseDatosProductos.stream()
                        .filter(p -> p.getCodigo().equalsIgnoreCase(codigo))
                        .findFirst()
                        .orElse(null);
            }

            @Override
            public void actualizarDisponibilidad(String codigo, int cantidadReservada) {
                Producto p = obtenerDetallesProducto(codigo);
                if (p != null) {
                    p.reducirStock(cantidadReservada);
                }
            }
        };

        // Implementación del notificador
        notificadorReal = queja -> {
            System.out.println("\n[SISTEMA DE CORREO] Enviando email al Gerente...");
            System.out.println("   -> Queja de: " + queja.getCliente().getNombre());
            System.out.println("   -> Detalle: " + queja.getDescripcion());
        };
    }

    // --- BUCLE PRINCIPAL (UI de Consola) ---
    public void iniciar() {
        boolean salir = false;

        System.out.println("==========================================");
        System.out.println("  Bienvenida a TeleVentas, " + clienteActual.getNombre());
        System.out.println("==========================================");

        while (!salir) {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Ver Catálogo de Productos");
            System.out.println("2. Iniciar nueva Orden de Compra");
            System.out.println("3. Agregar Producto a la Orden");
            System.out.println("4. Pagar y Confirmar Orden");
            System.out.println("5. Panel de Logística (Empaquetar y Enviar)");
            System.out.println("6. Presentar una Queja");
            System.out.println("0. Salir del Sistema");
            System.out.print("Selecciona una opción: ");

            String opcion = scanner.nextLine();

            try {
                switch (opcion) {
                    case "1": mostrarCatalogo(); break;
                    case "2": crearNuevaOrden(); break;
                    case "3": agregarProductoAOrden(); break;
                    case "4": confirmarYPagarOrden(); break;
                    case "5": procesarLogistica(); break;
                    case "6": registrarQueja(); break;
                    case "0": salir = true; System.out.println("¡Hasta pronto!"); break;
                    default: System.out.println("Opción no válida. Intenta de nuevo.");
                }
            } catch (Exception e) {
                System.out.println("Error procesando la solicitud: " + e.getMessage());
            }
        }
        scanner.close();
    }

    // --- LÓGICA DE LAS OPCIONES ---
    private void mostrarCatalogo() {
        System.out.println("\n--- CATÁLOGO ACTUAL ---");
        for (Producto p : baseDatosProductos) {
            System.out.println(p.getDetalles());
        }
    }

    private void crearNuevaOrden() {
        // Solicitamos método de pago inicial (Tarjeta por defecto)
        System.out.print("Ingresa el número de tu tarjeta de crédito: ");
        String numero = scanner.nextLine();
        PagoTarjetaCredito pago = new PagoTarjetaCredito(numero, clienteActual.getNombre());
        
        this.ordenActual = clienteActual.crearOrden(pago);
        System.out.println("¡Orden creada con éxito! Ya puedes agregar productos.");
    }

    private void agregarProductoAOrden() {
        if (ordenActual == null) {
            System.out.println("Primero debes crear una orden (Opción 2).");
            return;
        }

        mostrarCatalogo();
        System.out.print("\nIngresa el CÓDIGO del producto que deseas: ");
        String codigo = scanner.nextLine();

        Producto productoDeseado = inventarioReal.obtenerDetallesProducto(codigo);
        
        if (productoDeseado == null) {
            System.out.println("Producto no encontrado.");
            return;
        }

        System.out.print("Ingresa la cantidad: ");
        int cantidad = Integer.parseInt(scanner.nextLine());

        if (cantidad > productoDeseado.getCantidadDisponible()) {
            System.out.println("No hay suficiente stock disponible.");
            return;
        }

        ordenActual.agregarItem(productoDeseado, cantidad);
        System.out.println("Producto agregado. Total actual de la orden: $" + ordenActual.calcularTotal());
    }

    private void confirmarYPagarOrden() {
        if (ordenActual == null) {
            System.out.println("No hay una orden activa.");
            return;
        }

        System.out.println("El total a cobrar es: $" + ordenActual.calcularTotal());
        System.out.print("¿Deseas confirmar el pago? (S/N): ");
        String respuesta = scanner.nextLine();

        if (respuesta.equalsIgnoreCase("S")) {
            ordenActual.confirmar(inventarioReal);
            System.out.println("¡Pago exitoso! La orden ha sido confirmada.");
            System.out.println("Revisa el catálogo (Opción 1) para ver cómo el stock disminuyó.");
        } else {
            System.out.println("Pago cancelado.");
        }
    }

    private void procesarLogistica() {
        if (ordenActual == null) {
            System.out.println("No hay órdenes pendientes para enviar.");
            return;
        }

        System.out.println("\n--- SIMULANDO PANEL DE LOGÍSTICA ---");
        AgenteDeposito agente = new AgenteDeposito("EMP-01", "Carlos");
        EmpresaTransporte transporte = new EmpresaTransporte("T-01", "ServiEntrega");

        System.out.println("Agente " + "Carlos" + " empaquetando orden...");
        agente.empaquetarPedido(ordenActual);
        
        System.out.println("Delegando a transportadora...");
        agente.determinarLogistica(ordenActual, transporte);
        System.out.println("El paquete está en camino al cliente.");
    }

    private void registrarQueja() {
        System.out.print("Ingresa el motivo de tu queja: ");
        String motivo = scanner.nextLine();
        clienteActual.presentarQueja(motivo, notificadorReal);
        System.out.println("Tu queja ha sido registrada y enviada a gerencia inmediatamente.");
    }
}