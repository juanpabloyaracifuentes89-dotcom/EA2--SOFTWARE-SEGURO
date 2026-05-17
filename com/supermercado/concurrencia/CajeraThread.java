package com.supermercado.concurrencia;

import com.supermercado.modelo.Cliente;
import com.supermercado.modelo.Producto;
import com.supermercado.vista.SupermercadoGUI;

import java.util.List;

/**
 * Clase que simula a una cajera del supermercado.
 * Hereda de la clase Thread para permitir el procesamiento concurrente de múltiples clientes.
 * Ahora procesa de forma secuencial una lista de clientes asignados a su caja.
 */
public class CajeraThread extends Thread {
    private String nombre;
    private List<Cliente> clientes;
    private SupermercadoGUI gui;

    /**
     * Constructor de la clase CajeraThread.
     * 
     * @param nombre Nombre identificador de la cajera (ej. "Cajera 1").
     * @param clientes La lista de clientes que esta cajera va a atender secuencialmente.
     * @param gui Referencia a la ventana de la interfaz gráfica para enviar los logs.
     */
    public CajeraThread(String nombre, List<Cliente> clientes, SupermercadoGUI gui) {
        this.nombre = nombre;
        this.clientes = clientes;
        this.gui = gui;
    }

    /**
     * Método principal del hilo. Contiene la lógica que se ejecutará de forma concurrente
     * cuando se llame al método .start() desde la clase Main.
     * Simula el cobro de cada producto de cada cliente en su fila y calcula el tiempo transcurrido.
     */
    @Override
    public void run() {
        this.gui.agregarMensaje(">>>> [" + this.nombre + "] Inicia su turno con " + this.clientes.size() + " clientes en la fila.");

        int facturaCorrelativo = 1;

        // Procesar cliente a cliente de manera secuencial en esta caja
        for (Cliente clienteActual : this.clientes) {
            this.gui.agregarMensaje("[" + this.nombre + "] Inicia atención al " + clienteActual.getNombre());

            double costoTotal = 0;
            int tiempoTotalSegundos = 0;
            
            // Constructor de la factura para el cliente actual
            StringBuilder factura = new StringBuilder();
            factura.append("\n========================================\n");
            factura.append("             FACTURA #").append(this.nombre.replaceAll("[^0-9]", "")).append("-").append(facturaCorrelativo++).append("\n");
            factura.append(" Cliente: ").append(clienteActual.getNombre()).append("\n");
            factura.append(" Atendido por: ").append(this.nombre).append("\n");
            factura.append("----------------------------------------\n");

            // Iterar sobre todos los productos del carrito del cliente actual
            for (int i = 0; i < clienteActual.getProductos().size(); i++) {
                Producto producto = clienteActual.getProductos().get(i);
                
                // Mensaje en tiempo real del escaneo del producto
                this.gui.agregarMensaje(" > [" + this.nombre + "] escaneando " + producto.getNombre() + " (Tardará " + producto.getTiempoProcesamientoSegundos() + "s)...");
                
                // Simular el tiempo de procesamiento
                this.esperarXsegundos(producto.getTiempoProcesamientoSegundos());
                
                costoTotal += producto.getPrecio();
                tiempoTotalSegundos += producto.getTiempoProcesamientoSegundos();

                // Agregar detalle del producto a la factura final
                factura.append(String.format(" - %-20s $%.2f\n", producto.getNombre(), producto.getPrecio()));
            }

            factura.append("----------------------------------------\n");
            factura.append(String.format(" TOTAL A PAGAR:         $%.2f\n", costoTotal));
            factura.append(" TIEMPO DE PROCESAMIENTO: ").append(tiempoTotalSegundos).append(" segundos\n");
            factura.append("========================================\n");

            // Mostrar la factura una vez la cajera ha terminado con este cliente
            this.gui.agregarMensaje(factura.toString());
        }
        
        this.gui.agregarMensaje("<<<< [" + this.nombre + "] Ha terminado de atender a toda su fila.");
    }

    /**
     * Método auxiliar para simular el paso del tiempo.
     * Convierte los segundos del producto a milisegundos y pausa la ejecución de este hilo específico.
     * 
     * @param segundos Tiempo en segundos que se debe esperar.
     */
    private void esperarXsegundos(int segundos) {
        try {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
