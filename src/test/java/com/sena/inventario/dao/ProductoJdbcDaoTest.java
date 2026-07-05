package com.sena.inventario.dao;

import com.sena.inventario.config.ConexionBaseDatos;
import com.sena.inventario.config.InicializadorBaseDatos;
import com.sena.inventario.model.Producto;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ProductoJdbcDaoTest {

    private final ProductoDao productoDao = new ProductoJdbcDao();

    @BeforeEach
    void prepararBaseDatos() throws SQLException {
        System.setProperty("db.url", "jdbc:h2:mem:inventario_test;MODE=MySQL;DATABASE_TO_UPPER=false;DB_CLOSE_DELAY=-1");
        System.setProperty("db.user", "sa");
        System.setProperty("db.password", "");

        InicializadorBaseDatos.crearTablas();
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             Statement sentencia = conexion.createStatement()) {
            sentencia.executeUpdate("DELETE FROM productos");
        }
    }

    @AfterAll
    static void limpiarConfiguracion() {
        System.clearProperty("db.url");
        System.clearProperty("db.user");
        System.clearProperty("db.password");
    }

    @Test
    void debeCrearYConsultarProducto() {
        Producto producto = new Producto("Teclado", "Teclado mecanico", 8, new BigDecimal("120000"), "Perifericos");

        Producto creado = productoDao.crear(producto);
        Optional<Producto> encontrado = productoDao.buscarPorId(creado.getId());

        assertNotNull(creado.getId());
        assertTrue(encontrado.isPresent());
        assertEquals("Teclado", encontrado.get().getNombre());
        assertEquals(new BigDecimal("120000.00"), encontrado.get().getPrecio());
    }

    @Test
    void debeListarProductosRegistrados() {
        productoDao.crear(new Producto("Mouse", "Mouse optico", 15, new BigDecimal("35000"), "Perifericos"));
        productoDao.crear(new Producto("Monitor", "Monitor LED", 4, new BigDecimal("650000"), "Pantallas"));

        List<Producto> productos = productoDao.listarTodos();

        assertEquals(2, productos.size());
    }

    @Test
    void debeActualizarProducto() {
        Producto creado = productoDao.crear(new Producto("Silla", "Silla basica", 3, new BigDecimal("180000"), "Mobiliario"));
        creado.setNombre("Silla ergonomica");
        creado.setDescripcion("Silla con soporte lumbar");
        creado.setCantidad(5);
        creado.setPrecio(new BigDecimal("240000"));
        creado.setCategoria("Oficina");

        boolean actualizado = productoDao.actualizar(creado);
        Producto encontrado = productoDao.buscarPorId(creado.getId()).orElseThrow();

        assertTrue(actualizado);
        assertEquals("Silla ergonomica", encontrado.getNombre());
        assertEquals(5, encontrado.getCantidad());
        assertEquals("Oficina", encontrado.getCategoria());
    }

    @Test
    void debeEliminarProducto() {
        Producto creado = productoDao.crear(new Producto("Cable HDMI", "Cable de dos metros", 10, new BigDecimal("22000"), "Accesorios"));

        boolean eliminado = productoDao.eliminar(creado.getId());

        assertTrue(eliminado);
        assertFalse(productoDao.buscarPorId(creado.getId()).isPresent());
    }
}
