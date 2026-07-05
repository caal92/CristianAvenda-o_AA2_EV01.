package com.sena.inventario.service;

import com.sena.inventario.dao.ProductoDao;
import com.sena.inventario.exception.DatoInvalidoException;
import com.sena.inventario.model.Producto;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public class ProductoService {

    private static final int LONGITUD_MAXIMA_NOMBRE = 80;
    private static final int LONGITUD_MAXIMA_DESCRIPCION = 255;
    private static final int LONGITUD_MAXIMA_CATEGORIA = 60;

    private final ProductoDao productoDao;

    public ProductoService(ProductoDao productoDao) {
        this.productoDao = productoDao;
    }

    public Producto registrarProducto(String nombre, String descripcion, int cantidad, BigDecimal precio, String categoria) {
        Producto producto = new Producto(
                validarTexto("nombre", nombre, LONGITUD_MAXIMA_NOMBRE),
                validarTexto("descripcion", descripcion, LONGITUD_MAXIMA_DESCRIPCION),
                validarCantidad(cantidad),
                validarPrecio(precio),
                validarTexto("categoria", categoria, LONGITUD_MAXIMA_CATEGORIA)
        );
        return productoDao.crear(producto);
    }

    public List<Producto> listarProductos() {
        return productoDao.listarTodos();
    }

    public Optional<Producto> buscarProducto(long id) {
        validarId(id);
        return productoDao.buscarPorId(id);
    }

    public boolean actualizarProducto(long id, String nombre, String descripcion, int cantidad, BigDecimal precio, String categoria) {
        validarId(id);
        Producto producto = new Producto(
                validarTexto("nombre", nombre, LONGITUD_MAXIMA_NOMBRE),
                validarTexto("descripcion", descripcion, LONGITUD_MAXIMA_DESCRIPCION),
                validarCantidad(cantidad),
                validarPrecio(precio),
                validarTexto("categoria", categoria, LONGITUD_MAXIMA_CATEGORIA)
        );
        producto.setId(id);
        return productoDao.actualizar(producto);
    }

    public boolean eliminarProducto(long id) {
        validarId(id);
        return productoDao.eliminar(id);
    }

    private void validarId(long id) {
        if (id <= 0) {
            throw new DatoInvalidoException("El identificador debe ser mayor que cero.");
        }
    }

    private String validarTexto(String campo, String valor, int longitudMaxima) {
        if (valor == null || valor.isBlank()) {
            throw new DatoInvalidoException("El campo " + campo + " es obligatorio.");
        }

        String valorNormalizado = valor.strip();
        if (valorNormalizado.length() > longitudMaxima) {
            throw new DatoInvalidoException("El campo " + campo + " supera la longitud permitida.");
        }
        return valorNormalizado;
    }

    private int validarCantidad(int cantidad) {
        if (cantidad < 0) {
            throw new DatoInvalidoException("La cantidad no puede ser negativa.");
        }
        return cantidad;
    }

    private BigDecimal validarPrecio(BigDecimal precio) {
        if (precio == null || precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new DatoInvalidoException("El precio no puede ser negativo.");
        }
        return precio;
    }
}
