package com.sena.inventario.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Producto {

    private Long id;
    private String nombre;
    private String descripcion;
    private int cantidad;
    private BigDecimal precio;
    private String categoria;
    private LocalDateTime fechaCreacion;

    public Producto() {
    }

    public Producto(String nombre, String descripcion, int cantidad, BigDecimal precio, String categoria) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precio = precio;
        this.categoria = categoria;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %d | Nombre: %s | Categoria: %s | Cantidad: %d | Precio: $%,.2f",
                id,
                nombre,
                categoria,
                cantidad,
                precio
        );
    }
}
