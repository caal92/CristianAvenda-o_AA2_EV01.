package com.sena.inventario.util;

import java.math.BigDecimal;
import java.util.Scanner;

public class EntradaConsola {

    private final Scanner scanner;

    public EntradaConsola(Scanner scanner) {
        this.scanner = scanner;
    }

    public String leerTextoObligatorio(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine().strip();
            if (!valor.isBlank()) {
                return valor;
            }
            System.out.println("El valor es obligatorio.");
        }
    }

    public String leerTextoOpcional(String mensaje, String valorActual) {
        System.out.print(mensaje + " [" + valorActual + "]: ");
        String valor = scanner.nextLine().strip();
        return valor.isBlank() ? valorActual : valor;
    }

    public int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine().strip();
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    public int leerEnteroOpcional(String mensaje, int valorActual) {
        while (true) {
            System.out.print(mensaje + " [" + valorActual + "]: ");
            String valor = scanner.nextLine().strip();
            if (valor.isBlank()) {
                return valorActual;
            }
            try {
                return Integer.parseInt(valor);
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un numero entero valido.");
            }
        }
    }

    public long leerLong(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine().strip();
            try {
                return Long.parseLong(valor);
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un identificador valido.");
            }
        }
    }

    public BigDecimal leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine().strip();
            try {
                return new BigDecimal(valor);
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un valor decimal valido.");
            }
        }
    }

    public BigDecimal leerDecimalOpcional(String mensaje, BigDecimal valorActual) {
        while (true) {
            System.out.print(mensaje + " [" + valorActual + "]: ");
            String valor = scanner.nextLine().strip();
            if (valor.isBlank()) {
                return valorActual;
            }
            try {
                return new BigDecimal(valor);
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un valor decimal valido.");
            }
        }
    }

    public boolean confirmar(String mensaje) {
        System.out.print(mensaje + " (s/n): ");
        String respuesta = scanner.nextLine().strip().toLowerCase();
        return respuesta.equals("s") || respuesta.equals("si");
    }
}
