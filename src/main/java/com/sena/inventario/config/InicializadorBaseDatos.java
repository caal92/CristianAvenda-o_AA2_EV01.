package com.sena.inventario.config;

import com.sena.inventario.exception.OperacionBaseDatosException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public final class InicializadorBaseDatos {

    private static final String SCRIPT_CREACION_TABLAS = "db/schema.sql";

    private InicializadorBaseDatos() {
    }

    public static void crearTablas() {
        try (Connection conexion = ConexionBaseDatos.obtenerConexion()) {
            ejecutarScript(conexion, SCRIPT_CREACION_TABLAS);
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible inicializar la base de datos.", ex);
        }
    }

    private static void ejecutarScript(Connection conexion, String rutaRecurso) {
        String script = leerRecurso(rutaRecurso);
        StringBuilder sentencia = new StringBuilder();

        for (String linea : script.split("\\R")) {
            String lineaLimpia = linea.strip();
            if (lineaLimpia.isEmpty() || lineaLimpia.startsWith("--")) {
                continue;
            }

            sentencia.append(linea).append(System.lineSeparator());
            if (lineaLimpia.endsWith(";")) {
                ejecutarSentencia(conexion, sentencia.toString());
                sentencia.setLength(0);
            }
        }

        if (!sentencia.toString().isBlank()) {
            ejecutarSentencia(conexion, sentencia.toString());
        }
    }

    private static String leerRecurso(String rutaRecurso) {
        try (InputStream entrada = InicializadorBaseDatos.class
                .getClassLoader()
                .getResourceAsStream(rutaRecurso)) {
            if (entrada == null) {
                throw new OperacionBaseDatosException("No se encontro el recurso " + rutaRecurso + ".", null);
            }

            StringBuilder contenido = new StringBuilder();
            try (BufferedReader lector = new BufferedReader(new InputStreamReader(entrada, StandardCharsets.UTF_8))) {
                String linea;
                while ((linea = lector.readLine()) != null) {
                    contenido.append(linea).append(System.lineSeparator());
                }
            }
            return contenido.toString();
        } catch (IOException ex) {
            throw new OperacionBaseDatosException("No fue posible leer el script de base de datos.", ex);
        }
    }

    private static void ejecutarSentencia(Connection conexion, String sql) {
        String sentenciaSql = sql.replace(";", "").strip();
        if (sentenciaSql.isBlank()) {
            return;
        }

        try (Statement sentencia = conexion.createStatement()) {
            sentencia.execute(sentenciaSql);
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible ejecutar la sentencia SQL: " + sentenciaSql, ex);
        }
    }
}
