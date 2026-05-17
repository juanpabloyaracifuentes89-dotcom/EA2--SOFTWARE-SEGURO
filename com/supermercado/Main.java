package com.supermercado;

import com.supermercado.vista.SupermercadoGUI;
import javax.swing.SwingUtilities;

/**
 * Clase principal que inicializa y arranca la simulación del supermercado.
 * Se encarga de instanciar y mostrar la interfaz gráfica al usuario.
 */
public class Main {
    /**
     * Método de entrada principal de la aplicación.
     * 
     * @param args Argumentos de línea de comandos.
     */
    public static void main(String[] args) {
        // Ejecutar la creación de la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                SupermercadoGUI ventana = new SupermercadoGUI();
                ventana.setVisible(true);
            }
        });
    }
}
