package com.supermercado.modelo;

import java.util.List;

/**
 * Clase que representa a un cliente del supermercado.
 * Almacena el nombre del cliente y la lista de productos que desea comprar.
 */
public class Cliente {
    private String nombre;
    private List<Producto> productos;

    /**
     * Constructor de la clase Cliente.
     * 
     * @param nombre Nombre del cliente.
     * @param productos Lista de objetos Producto que el cliente lleva en su carrito.
     */
    public Cliente(String nombre, List<Producto> productos) {
        this.nombre = nombre;
        this.productos = productos;
    }

    // --- Getters y Setters ---

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}
