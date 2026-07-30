package com.loops;

import java.util.ArrayList;
import java.util.List;

/**
 * Clase encargada de generar la tabla de multiplicar de un número entero.
 *
 * Dado un número n, genera los múltiplos n * i para i entre 1 y 10,
 * en el formato "n x i = resultado".
 */
public class MultiplicationTable {

    private final int number;

    public MultiplicationTable(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    /**
     * Genera la tabla de multiplicar como una lista de líneas de texto.
     *
     * @return Lista con las 10 líneas, en formato "n x i = resultado".
     */
    public List<String> generate() {
        List<String> lines = new ArrayList<>();

        for (int i = 1; i <= 10; i++) {
            lines.add(getLine(i));
        }

        return lines;
    }

    /**
     * Devuelve una única línea de la tabla para un multiplicador dado.
     *
     * @param i Multiplicador entre 1 y 10.
     * @return Línea con el formato "n x i = resultado".
     */
    public String getLine(int i) {
        int result = number * i;
        return number + " x " + i + " = " + result;
    }

    /**
     * Imprime la tabla de multiplicar completa en consola, una línea por multiplicador.
     */
    public void print() {
        for (String line : generate()) {
            System.out.println(line);
        }
    }
}