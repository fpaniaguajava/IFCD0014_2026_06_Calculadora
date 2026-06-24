package com.fernandopaniagua.calculadora;

public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }

    public int modulo(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede calcular el módulo con divisor cero");
        }
        return a % b;
    }

    public int potencia(int base, int exponente) {
        return (int) Math.pow(base, exponente);
    }

    public int valorAbsoluto(int numero) {
        return Math.abs(numero);
    }
}
