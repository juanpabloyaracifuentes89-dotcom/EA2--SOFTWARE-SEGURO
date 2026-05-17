package com.supermercado.modelo;

/**
 * Clase que representa un producto dentro del supermercado.
 * Contiene la información básica del artículo a comprar.
 */
public class Producto {
    private String nombre;
    private double precio;
    private int tiempoProcesamientoSegundos;

    /**
     * Constructor de la clase Producto.
     * 
     * @param nombre Nombre del producto.
     * @param precio Costo del producto.
     * @param tiempoProcesamientoSegundos Tiempo simulado en segundos que tarda la cajera en pasar el producto.
     */
    public Producto(String nombre, double precio, int tiempoProcesamientoSegundos) {
        this.nombre = nombre;
        this.precio = precio;
        this.tiempoProcesamientoSegundos = tiempoProcesamientoSegundos;
    }

    // --- Getters y Setters ---

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getTiempoProcesamientoSegundos() {
        return tiempoProcesamientoSegundos;
    }

    public void setTiempoProcesamientoSegundos(int tiempoProcesamientoSegundos) {
        this.tiempoProcesamientoSegundos = tiempoProcesamientoSegundos;
    }
}
