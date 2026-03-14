package com.televentas.presentacion;

import com.televentas.enums.EstadoOrden;
import com.televentas.enums.TipoQueja;
import com.televentas.infraestructura.PagoTarjetaCredito;
import com.televentas.interfaces.INotificadorGerencia;
import com.televentas.interfaces.ISistemaInventario;
import com.televentas.modelos.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class AplicacionInteractiva {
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

    private void inicializarDatos() {
        baseDatosProductos.add(new Producto("P001", "Teclado Mecánico RGB", 85.00, 10));
        baseDatosProductos.add(new Producto("P002", "Mouse Inalámbrico", 25.50, 50));
        baseDatosProductos.add(new Producto("P003", "Monitor 24 pulgadas", 150.00, 5));
        baseDatosProductos.add(new Producto("P004", "Silla Ergonómica", 200.00, 2));

        clienteActual = new Cliente("CLI-999", "Dana", "dana@dev.com");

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

        notificadorReal = queja -> {
            System.out.println("\n[SISTEMA DE CORREO] Enviando email al Gerente...");
            System.out.println("   -> Queja de: " + queja.getCliente().getNombre());
            System.out.println("   -> Detalle: " + queja.getDescripcion());
        };
    }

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

    private void mostrarCatalogo() {
        System.out.println("\n--- CATÁLOGO ACTUAL ---");
        for (Producto p : baseDatosProductos) {
            System.out.println(p.getDetalles());
        }
    }

    private void crearNuevaOrden() {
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
        } else {
            System.out.println("Pago cancelado.");
        }
    }

    private void procesarLogistica() {
        if (ordenActual == null) {
            System.out.println("No hay órdenes pendientes para enviar.");
            return;
        }

        System.out.println("\n--- PANEL DE LOGÍSTICA ---");
        AgenteDeposito agente = new AgenteDeposito("EMP-01", "Carlos");
        EmpresaTransporte transporte = new EmpresaTransporte("T-01", "ServiEntrega");

        agente.empaquetarPedido(ordenActual);
        agente.determinarLogistica(ordenActual, transporte);
    }

    private void registrarQueja() {
        System.out.println("\n========================================");
        System.out.println("     FORMULARIO DE QUEJA / RECLAMO");
        System.out.println("========================================");
        
        System.out.println("\n--- SELECCIONA EL TIPO DE QUEJA ---");
        System.out.println("Los motivos disponibles son:");
        for (int i = 0; i < TipoQueja.values().length; i++) {
            TipoQueja tipo = TipoQueja.values()[i];
            System.out.println((i + 1) + ". " + tipo.name() + " - " + tipo.getDescripcion());
        }
        System.out.print("\nSelecciona el número del motivo: ");
        int opcionTipo = Integer.parseInt(scanner.nextLine());
        
        if (opcionTipo < 1 || opcionTipo > TipoQueja.values().length) {
            System.out.println("Opción inválida. Proceso cancelado.");
            return;
        }
        TipoQueja tipoSeleccionado = TipoQueja.values()[opcionTipo - 1];
        
        System.out.println("\n--- DATOS DEL PRODUCTO ---");
        System.out.print("Ingresa el CÓDIGO del producto: ");
        String codigoProducto = scanner.nextLine();
        
        Producto producto = inventarioReal.obtenerDetallesProducto(codigoProducto);
        
        if (producto == null) {
            System.out.println("\nERROR: El producto con código '" + codigoProducto + "' no existe en el catálogo.");
            System.out.println("Por favor verifica el código e intenta nuevamente.");
            return;
        }
        
        String nombreProducto = producto.getDetalles();
        
        System.out.print("Ingresa el ID de la orden de compra (opcional, Enter si no aplica): ");
        String ordenId = scanner.nextLine();
        if (ordenId.trim().isEmpty()) {
            ordenId = null;
        }
        
        System.out.println("\n--- DESCRIPCIÓN DEL PROBLEMA ---");
        System.out.print("Describe detalladamente el problema: ");
        String descripcion = scanner.nextLine();
        
        System.out.print("Proporciona evidencia o detalles adicionales (opcional): ");
        String evidencia = scanner.nextLine();
        
        System.out.println("\n--- RESUMEN DE LA QUEJA ---");
        System.out.println("Tipo de Queja: " + tipoSeleccionado.getDescripcion());
        System.out.println("Código Producto: " + codigoProducto);
        System.out.println("Producto: " + nombreProducto);
        System.out.println("Orden: " + (ordenId != null ? ordenId : "No especificada"));
        System.out.println("Descripción: " + descripcion);
        
        System.out.print("\n¿Confirmas el envío de esta queja? (S/N): ");
        String confirmar = scanner.nextLine();
        
        if (confirmar.equalsIgnoreCase("S")) {
            Queja quejaRegistrada = clienteActual.presentarQueja(
                codigoProducto,
                nombreProducto,
                tipoSeleccionado,
                descripcion,
                evidencia,
                ordenId,
                notificadorReal
            );
            
            System.out.println("\n========================================");
            System.out.println("     QUEJA REGISTRADA CON ÉXITO");
            System.out.println("========================================");
            System.out.println("Tu número de seguimiento es: " + quejaRegistrada.getIdQueja());
            System.out.println("Estado actual: " + quejaRegistrada.getEstado());
            System.out.println("Te contactaremos pronto para resolver tu inconveniente.");
            System.out.println("========================================");
        } else {
            System.out.println("\nQueja cancelada. No se ha registrado ningún dato.");
        }
    }
}