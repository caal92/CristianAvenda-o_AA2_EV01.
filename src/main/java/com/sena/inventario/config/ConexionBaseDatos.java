package com.sena.inventario.config;

import com.sena.inventario.exception.OperacionBaseDatosException;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Locale;
import java.util.Properties;

public final class ConexionBaseDatos {

    private static final String ARCHIVO_PROPIEDADES = "database.properties";
    private static final String URL_PREDETERMINADA = "jdbc:h2:./data/inventario;MODE=MySQL;DATABASE_TO_UPPER=false";
    private static final String USUARIO_PREDETERMINADO = "sa";
    private static final String CLAVE_PREDETERMINADA = "";

    private ConexionBaseDatos() {
    }

    public static Connection obtenerConexion() {
        try {
            return DriverManager.getConnection(
                    obtenerPropiedad("db.url", URL_PREDETERMINADA),
                    obtenerPropiedad("db.user", USUARIO_PREDETERMINADO),
                    obtenerPropiedad("db.password", CLAVE_PREDETERMINADA)
            );
        } catch (SQLException ex) {
            throw new OperacionBaseDatosException("No fue posible conectar con la base de datos.", ex);
        }
    }

    private static String obtenerPropiedad(String llave, String valorPredeterminado) {
        String valorSistema = System.getProperty(llave);
        if (valorSistema != null && !valorSistema.isBlank()) {
            return valorSistema;
        }

        String llaveEntorno = llave.toUpperCase(Locale.ROOT).replace('.', '_');
        String valorEntorno = System.getenv(llaveEntorno);
        if (valorEntorno != null && !valorEntorno.isBlank()) {
            return valorEntorno;
        }

        return cargarPropiedades().getProperty(llave, valorPredeterminado);
    }

    private static Properties cargarPropiedades() {
        Properties propiedades = new Properties();
        try (InputStream entrada = ConexionBaseDatos.class
                .getClassLoader()
                .getResourceAsStream(ARCHIVO_PROPIEDADES)) {
            if (entrada != null) {
                propiedades.load(entrada);
            }
            return propiedades;
        } catch (IOException ex) {
            throw new OperacionBaseDatosException("No fue posible leer la configuracion de la base de datos.", ex);
        }
    }
}
