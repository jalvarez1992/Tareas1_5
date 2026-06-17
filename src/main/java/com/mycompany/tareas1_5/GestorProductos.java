package com.mycompany.tareas1_5;

import java.util.ArrayList;

public class GestorProductos {

    private ArrayList<Producto> listaProductos;

    public GestorProductos() {
        listaProductos = new ArrayList<>();
    }

    public boolean agregarProducto(Producto producto) {
        if (existeCodigo(producto.getCodigo())) {
            return false;
        }

        listaProductos.add(producto);
        return true;
    }

    public boolean editarProducto(String codigoOriginal, Producto productoEditado) {
        Producto productoActual = buscarProducto(codigoOriginal);

        if (productoActual == null) {
            return false;
        }

        if (!codigoOriginal.equalsIgnoreCase(productoEditado.getCodigo())
                && existeCodigo(productoEditado.getCodigo())) {
            return false;
        }

        productoActual.setCodigo(productoEditado.getCodigo());
        productoActual.setNombre(productoEditado.getNombre());
        productoActual.setPrecio(productoEditado.getPrecio());
        return true;
    }

    public ArrayList<Producto> obtenerProductos() {
        return listaProductos;
    }

    public Producto buscarProducto(String codigo) {
        for (Producto producto : listaProductos) {
            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }
        }
        return null;
    }

    public boolean existeCodigo(String codigo) {
        return buscarProducto(codigo) != null;
    }

    public boolean eliminarProducto(String codigo) {
        Producto producto = buscarProducto(codigo);

        if (producto != null) {
            listaProductos.remove(producto);
            return true;
        }

        return false;
    }
}
