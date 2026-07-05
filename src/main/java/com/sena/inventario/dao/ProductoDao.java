package com.sena.inventario.dao;

import com.sena.inventario.model.Producto;

import java.util.List;
import java.util.Optional;

public interface ProductoDao {

    Producto crear(Producto producto);

    Optional<Producto> buscarPorId(long id);

    List<Producto> listarTodos();

    boolean actualizar(Producto producto);

    boolean eliminar(long id);
}
