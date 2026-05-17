package com.supermercado.vista;

import com.supermercado.concurrencia.CajeraThread;
import com.supermercado.modelo.Cliente;
import com.supermercado.modelo.Producto;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Ventana principal de la simulación del supermercado.
 */
public class SupermercadoGUI extends JFrame {

    private JTextArea textAreaLogs;
    private JButton btnIniciar;
    private JSpinner spinnerClientes;

    public SupermercadoGUI() {
        // Configuración básica de la ventana
        setTitle("Simulación Concurrente - Supermercado");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Centrar en pantalla
        setLayout(new BorderLayout(10, 10));

        // Título superior
        JLabel lblTitulo = new JLabel("Simulación de Cobro con Hilos (Concurrencia)", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(lblTitulo, BorderLayout.NORTH);

        // Área de texto para logs
        textAreaLogs = new JTextArea();
        textAreaLogs.setEditable(false);
        textAreaLogs.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(textAreaLogs);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Registro de Actividad en las Cajas"));
        add(scrollPane, BorderLayout.CENTER);

        // Panel inferior con configuración y botón
        JPanel panelInferior = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        
        JLabel lblClientes = new JLabel("Cantidad de Clientes:");
        lblClientes.setFont(new Font("Arial", Font.BOLD, 14));
        
        spinnerClientes = new JSpinner(new SpinnerNumberModel(3, 1, 50, 1));
        spinnerClientes.setFont(new Font("Arial", Font.PLAIN, 14));
        
        btnIniciar = new JButton("Iniciar Simulación");
        btnIniciar.setFont(new Font("Arial", Font.BOLD, 16));
        btnIniciar.setBackground(new Color(46, 204, 113));
        btnIniciar.setForeground(Color.WHITE);
        btnIniciar.setFocusPainted(false);
        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSimulacion();
            }
        });
        
        panelInferior.add(lblClientes);
        panelInferior.add(spinnerClientes);
        panelInferior.add(btnIniciar);
        
        add(panelInferior, BorderLayout.SOUTH);
    }

    /**
     * Método thread-safe para agregar texto a la consola gráfica de la ventana.
     * @param mensaje Texto a agregar.
     */
    public void agregarMensaje(String mensaje) {
        SwingUtilities.invokeLater(() -> {
            textAreaLogs.append(mensaje + "\n");
            // Auto scroll al final
            textAreaLogs.setCaretPosition(textAreaLogs.getDocument().getLength());
        });
    }

    /**
     * Lógica que se ejecuta al pulsar el botón. Genera clientes aleatoriamente según el JSpinner
     * y los distribuye equitativamente entre un número fijo de cajeras (hilos).
     */
    private void iniciarSimulacion() {
        btnIniciar.setEnabled(false); // Deshabilitar para evitar múltiples clicks
        textAreaLogs.setText(""); // Limpiar logs
        
        int numClientes = (Integer) spinnerClientes.getValue();
        int numCajerasFijas = 4; // Número fijo de cajas operando en el supermercado
        
        agregarMensaje("--- INICIANDO SIMULACIÓN DE COBRO EN EL SUPERMERCADO ---");
        agregarMensaje("Se generarán " + numClientes + " clientes dinámicamente.");
        agregarMensaje("Serán distribuidos entre " + numCajerasFijas + " cajeras operando simultáneamente.\n");

        // 1. Catálogo base de Productos
        Producto[] catalogo = {
            new Producto("Leche", 3500, 2),
            new Producto("Pan", 2000, 1),
            new Producto("Huevos", 15000, 3),
            new Producto("Arroz", 4000, 2),
            new Producto("Carne", 25000, 4),
            new Producto("Manzanas", 5000, 2),
            new Producto("Aceite", 12000, 2),
            new Producto("Galletas", 1500, 1)
        };

        Random random = new Random();
        long tiempoInicial = System.currentTimeMillis();

        // 2. Preparar listas independientes para cada cajera
        List<List<Cliente>> listasPorCajera = new ArrayList<>();
        for (int i = 0; i < numCajerasFijas; i++) {
            listasPorCajera.add(new ArrayList<>());
        }

        // 3. Crear todos los clientes y distribuirlos equitativamente (Round-Robin)
        for (int i = 1; i <= numClientes; i++) {
            List<Producto> productosCliente = new ArrayList<>();
            // Cada cliente comprará entre 1 y 5 productos al azar
            int cantProductos = random.nextInt(5) + 1; 
            
            for (int j = 0; j < cantProductos; j++) {
                int indexRandom = random.nextInt(catalogo.length);
                productosCliente.add(catalogo[indexRandom]);
            }
            
            Cliente cliente = new Cliente("Cliente Dinámico " + i, productosCliente);
            // Asignar el cliente a una cajera usando el módulo
            listasPorCajera.get(i % numCajerasFijas).add(cliente);
        }

        // 4. Crear los hilos de las Cajeras pasándoles su lista asignada
        List<CajeraThread> hilosCajeras = new ArrayList<>();
        for (int i = 0; i < numCajerasFijas; i++) {
            // Solo crear la cajera si tiene clientes en su fila
            if (!listasPorCajera.get(i).isEmpty()) {
                CajeraThread cajera = new CajeraThread("Cajera " + (i + 1), listasPorCajera.get(i), this);
                hilosCajeras.add(cajera);
            }
        }

        // Hilo extra para poder usar join() sin congelar la ventana gráfica
        new Thread(() -> {
            // 5. Iniciar todos los hilos
            for (CajeraThread cajera : hilosCajeras) {
                cajera.start();
            }

            // 6. Esperar a que TODAS las cajeras terminen
            for (CajeraThread cajera : hilosCajeras) {
                try {
                    cajera.join();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }

            long tiempoFinal = System.currentTimeMillis();
            long tiempoTotalSimulacion = (tiempoFinal - tiempoInicial) / 1000;

            agregarMensaje("--- SIMULACIÓN FINALIZADA ---");
            agregarMensaje("Tiempo total real de la simulación masiva (" + numClientes + " clientes): " + tiempoTotalSimulacion + " segundos");
            agregarMensaje("Observación: Las " + numCajerasFijas + " cajeras procesaron secuencialmente a sus clientes, operando en paralelo entre sí.");
            
            SwingUtilities.invokeLater(() -> btnIniciar.setEnabled(true));
        }).start();
    }
}
