package com.sena.inventario.app;

import com.sena.inventario.config.InicializadorBaseDatos;
import com.sena.inventario.dao.ProductoJdbcDao;
import com.sena.inventario.exception.DatoInvalidoException;
import com.sena.inventario.exception.OperacionBaseDatosException;
import com.sena.inventario.model.Producto;
import com.sena.inventario.service.ProductoService;
import com.sena.inventario.util.EntradaConsola;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class AplicacionInventario {

    private final ProductoService productoService;
    private final EntradaConsola entrada;

    public AplicacionInventario(ProductoService productoService, EntradaConsola entrada) {
        this.productoService = productoService;
        this.entrada = entrada;
    }

    public static void main(String[] args) {
        InicializadorBaseDatos.crearTablas();
        ProductoService productoService = new ProductoService(new ProductoJdbcDao());
        EntradaConsola entrada = new EntradaConsola(new Scanner(System.in));
        new AplicacionInventario(productoService, entrada).iniciar();
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = entrada.leerEntero("Seleccione una opcion: ");
            ejecutarOpcion(opcion);
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("=== Modulo de inventario ===");
        System.out.println("1. Registrar producto");
        System.out.println("2. Listar productos");
        System.out.println("3. Consultar producto por ID");
        System.out.println("4. Actualizar producto");
        System.out.println("5. Eliminar producto");
        System.out.println("0. Salir");
    }

    private void ejecutarOpcion(int opcion) {
        try {
            switch (opcion) {
                case 1 -> registrarProducto();
                case 2 -> listarProductos();
                case 3 -> consultarProducto();
                case 4 -> actualizarProducto();
                case 5 -> eliminarProducto();
                case 0 -> System.out.println("Aplicacion finalizada.");
                default -> System.out.println("Opcion no valida.");
            }
        } catch (DatoInvalidoException | OperacionBaseDatosException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void registrarProducto() {
        String nombre = entrada.leerTextoObligatorio("Nombre: ");
        String descripcion = entrada.leerTextoObligatorio("Descripcion: ");
        int cantidad = entrada.leerEntero("Cantidad: ");
        BigDecimal precio = entrada.leerDecimal("Precio: ");
        String categoria = entrada.leerTextoObligatorio("Categoria: ");

        Producto producto = productoService.registrarProducto(nombre, descripcion, cantidad, precio, categoria);
        System.out.println("Producto registrado: " + producto);
    }

    private void listarProductos() {
        List<Producto> productos = productoService.listarProductos();
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        productos.forEach(System.out::println);
    }

    private void consultarProducto() {
        long id = entrada.leerLong("ID del producto: ");
        productoService.buscarProducto(id)
                .ifPresentOrElse(
                        System.out::println,
                        () -> System.out.println("No se encontro un producto con ese ID.")
                );
    }

    private void actualizarProducto() {
        long id = entrada.leerLong("ID del producto a actualizar: ");
        Producto productoActual = productoService.buscarProducto(id).orElse(null);
        if (productoActual == null) {
            System.out.println("No se encontro un producto con ese ID.");
            return;
        }

        String nombre = entrada.leerTextoOpcional("Nombre", productoActual.getNombre());
        String descripcion = entrada.leerTextoOpcional("Descripcion", productoActual.getDescripcion());
        int cantidad = entrada.leerEnteroOpcional("Cantidad", productoActual.getCantidad());
        BigDecimal precio = entrada.leerDecimalOpcional("Precio", productoActual.getPrecio());
        String categoria = entrada.leerTextoOpcional("Categoria", productoActual.getCategoria());

        boolean actualizado = productoService.actualizarProducto(id, nombre, descripcion, cantidad, precio, categoria);
        System.out.println(actualizado ? "Producto actualizado." : "No fue posible actualizar el producto.");
    }

    private void eliminarProducto() {
        long id = entrada.leerLong("ID del producto a eliminar: ");
        Producto producto = productoService.buscarProducto(id).orElse(null);
        if (producto == null) {
            System.out.println("No se encontro un producto con ese ID.");
            return;
        }

        System.out.println(producto);
        if (!entrada.confirmar("Confirma la eliminacion del producto")) {
            System.out.println("Eliminacion cancelada.");
            return;
        }

        boolean eliminado = productoService.eliminarProducto(id);
        System.out.println(eliminado ? "Producto eliminado." : "No fue posible eliminar el producto.");
    }
}
