package com.sena.inventario.dao;

import com.sena.inventario.config.ConexionBaseDatos;
import com.sena.inventario.exception.OperacionBaseDatosException;
import com.sena.inventario.model.Producto;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductoJdbcDao implements ProductoDao {

    private static final String SQL_CREAR = """
            INSERT INTO productos (nombre, descripcion, cantidad, precio, categoria)
            VALUES (?, ?, ?, ?, ?)
            """;

    private static final String SQL_BUSCAR_POR_ID = """
            SELECT id, nombre, descripcion, cantidad, precio, categoria, fecha_creacion
            FROM productos
            WHERE id = ?
            """;

    private static final String SQL_LISTAR = """
            SELECT id, nombre, descripcion, cantidad, precio, categoria, fecha_creacion
            FROM productos
            ORDER BY id
            """;

    private static final String SQL_ACTUALIZAR = """
            UPDATE productos
            SET nombre = ?, descripcion = ?, cantidad = ?, precio = ?, categoria = ?
            WHERE id = ?
            """;

    private static final String SQL_ELIMINAR = "DELETE FROM productos WHERE id = ?";

    @Override
    public Producto crear(Producto producto) {
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_CREAR, Statement.RETURN_GENERATED_KEYS)) {

            asignarValoresProducto(sentencia, producto);
            sentencia.executeUpdate();

            try (ResultSet llavesGeneradas = sentencia.getGeneratedKeys()) {
                if (llavesGeneradas.next()) {
                    long id = llavesGeneradas.getLong(1);
                    return buscarPorId(id).orElseThrow(() -> new OperacionBaseDatosException(
                            "El producto fue creado, pero no pudo ser consultado.",
                            null
                    ));
                }
            }
            throw new OperacionBaseDatosException("No se obtuvo el identificador del producto creado.", null);
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible crear el producto.", ex);
        }
    }

    @Override
    public Optional<Producto> buscarPorId(long id) {
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_BUSCAR_POR_ID)) {

            sentencia.setLong(1, id);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    return Optional.of(mapearProducto(resultado));
                }
                return Optional.empty();
            }
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible consultar el producto.", ex);
        }
    }

    @Override
    public List<Producto> listarTodos() {
        List<Producto> productos = new ArrayList<>();
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_LISTAR);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {
                productos.add(mapearProducto(resultado));
            }
            return productos;
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible listar los productos.", ex);
        }
    }

    @Override
    public boolean actualizar(Producto producto) {
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ACTUALIZAR)) {

            asignarValoresProducto(sentencia, producto);
            sentencia.setLong(6, producto.getId());
            return sentencia.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible actualizar el producto.", ex);
        }
    }

    @Override
    public boolean eliminar(long id) {
        try (Connection conexion = ConexionBaseDatos.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(SQL_ELIMINAR)) {

            sentencia.setLong(1, id);
            return sentencia.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible eliminar el producto.", ex);
        }
    }

    private void asignarValoresProducto(PreparedStatement sentencia, Producto producto) throws SQLException {
        sentencia.setString(1, producto.getNombre());
        sentencia.setString(2, producto.getDescripcion());
        sentencia.setInt(3, producto.getCantidad());
        sentencia.setBigDecimal(4, producto.getPrecio());
        sentencia.setString(5, producto.getCategoria());
    }

    private Producto mapearProducto(ResultSet resultado) throws SQLException {
        Producto producto = new Producto();
        producto.setId(resultado.getLong("id"));
        producto.setNombre(resultado.getString("nombre"));
        producto.setDescripcion(resultado.getString("descripcion"));
        producto.setCantidad(resultado.getInt("cantidad"));
        producto.setPrecio(resultado.getBigDecimal("precio"));
        producto.setCategoria(resultado.getString("categoria"));

        Timestamp fechaCreacion = resultado.getTimestamp("fecha_creacion");
        if (fechaCreacion != null) {
            producto.setFechaCreacion(fechaCreacion.toLocalDateTime());
        }

        return producto;
    }
}
