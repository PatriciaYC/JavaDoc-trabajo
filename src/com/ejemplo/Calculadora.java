package com.ejemplo;

/**
 * Clase utilitaria con operaciones matemáticas básicas.
 * <p>
 * Ejemplo usado para generar documentación con JavaDoc.
 * </p>
 *
 * @author Patricia
 * @version 1.0
 */
public class Calculadora {

    /**
     * Suma dos valores y devuelve el resultado.
     *
     * @param a primer número
     * @param b segundo número
     * @return suma de {@code a} + {@code b}
     */
    public static int suma(int a, int b) {
        return a + b;
    }

    /**
     * Método principal de prueba.
     *
     * @param args argumentos de consola (no usados)
     */
    public static void main(String[] args) {
        System.out.println("Suma 3 + 5 = " + suma(3, 5));
    }
}
