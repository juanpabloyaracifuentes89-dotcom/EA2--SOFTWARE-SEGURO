# Simulación de Cobro en un Supermercado - Concurrencia en Java 🛒

Este proyecto es una aplicación desarrollada en Java (con interfaz gráfica en Swing) que simula el proceso de cobro en un supermercado. El objetivo principal de este sistema es demostrar el uso de la **programación concurrente (Hilos / Threads)** para optimizar tiempos de respuesta y procesar múltiples tareas de forma paralela.

## 📖 Contexto del Caso de Estudio
El Departamento de Tecnología en Desarrollo de Software de la IUDigital de Antioquia ha sido contactado para implementar una solución que simule el cobro en las cajas registradoras. El desafío principal es evitar el cuello de botella secuencial (atender a un solo cliente a la vez en todo el supermercado) aplicando hilos, de manera que un número fijo de cajeras puedan procesar las compras simultáneamente.

## 🚀 Características Principales

*   **Interfaz Gráfica (GUI):** Ventana interactiva y amigable creada con `Java Swing`.
*   **Generación Dinámica:** Permite al usuario generar dinámicamente desde 1 hasta 50 clientes con carritos de compras aleatorios.
*   **Verdadera Concurrencia:** Implementa un número limitado de recursos (Cajeras) operando como Hilos (`Thread`).
*   **Distribución de Carga (Balanceo):** Los clientes generados se reparten equitativamente (Round-Robin) entre las filas de las cajeras disponibles.
*   **Facturación Detallada:** Imprime un ticket o recibo detallado por cada cliente atendido, calculando costos totales y midiendo el tiempo de procesamiento en segundos.

## 📂 Estructura del Proyecto

El código fuente está estructurado usando buenas prácticas y paquetes lógicos:

```text
📁 src/com/supermercado
   ├── 📁 modelo/
   │   ├── Producto.java   (Entidad base con precio y tiempo)
   │   └── Cliente.java    (Contiene lista de productos)
   ├── 📁 concurrencia/
   │   └── CajeraThread.java (Clase core que hereda de Thread)
   ├── 📁 vista/
   │   └── SupermercadoGUI.java (Lógica de interfaz y balanceo)
   └── Main.java (Punto de entrada de la aplicación)
```

## 🛠️ Tecnologías y Conceptos Aplicados

*   **Lenguaje:** Java (JDK 8 o superior)
*   **Librerías:** `javax.swing` y `java.awt` para la interfaz.
*   **Concurrencia:** Uso de `Thread.start()`, `Thread.join()` y `Thread.sleep()`.
*   **Thread-Safety:** Uso de `SwingUtilities.invokeLater()` para actualizar la interfaz desde hilos secundarios sin generar excepciones.

## ⚙️ Cómo compilar y ejecutar

Puedes ejecutar el proyecto directamente desde tu IDE favorito (Visual Studio Code, Eclipse, IntelliJ IDEA, NetBeans) ubicando la clase `Main.java` y dándole clic en "Ejecutar" (Run).

Si deseas hacerlo desde la consola de comandos (terminal):

1. Abre tu terminal y navega hasta la carpeta raíz del proyecto.
2. Compila los archivos Java:
   ```bash
   mkdir bin
   javac -d bin src\com\supermercado\modelo\*.java src\com\supermercado\concurrencia\*.java src\com\supermercado\vista\*.java src\com\supermercado\Main.java
   ```
3. Ejecuta la aplicación:
   ```bash
   java -cp bin com.supermercado.Main
   ```

## 👨‍💻 Autores
* Proyecto desarrollado para la asignatura **Software Seguro - Bloque 2** (Semestre 5).
* **Participantes:** [NOMBRES DE LOS ESTUDIANTES AQUÍ] 
