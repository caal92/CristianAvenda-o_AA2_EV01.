package com.sena.inventario.exception;

public class OperacionBaseDatosException extends RuntimeException {

    public OperacionBaseDatosException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
