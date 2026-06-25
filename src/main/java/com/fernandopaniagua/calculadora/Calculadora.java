package com.fernandopaniagua.calculadora;

/**
 * Clase Calculadora que proporciona operaciones matemáticas básicas y avanzadas.
 * 
 * <p>Esta clase ofrece métodos para realizar cálculos aritméticos con números enteros,
 * incluyendo operaciones de suma, resta, multiplicación, división, módulo, potencia
 * y valor absoluto. Todos los métodos trabajarán con valores de tipo {@code int}.</p>
 * 
 * <p>La clase maneja excepciones en operaciones de división y módulo cuando el divisor
 * es cero, lanzando {@code ArithmeticException}.</p>
 * 
 * <p>Ejemplo de uso:</p>
 * <pre>
 * Calculadora calc = new Calculadora();
 * int resultado = calc.sumar(10, 5);  // resultado = 15
 * </pre>
 * 
 * @author Fernando Paniagua
 * @version 1.0
 * @since 1.0
 */
public class Calculadora {

    /**
     * Suma dos números enteros.
     * 
     * @param a el primer operando
     * @param b el segundo operando
     * @return la suma de a y b
     * 
     * @example
     * sumar(5, 3) retorna 8
     * sumar(-5, 3) retorna -2
     */
    public int sumar(int a, int b) {
        return a + b;
    }

    /**
     * Resta dos números enteros.
     * 
     * <p>Calcula el resultado de restar el segundo operando del primero.</p>
     * 
     * @param a el minuendo (número del cual se sustrae)
     * @param b el sustraendo (número que se sustrae)
     * @return la diferencia entre a y b
     * 
     * @example
     * restar(10, 3) retorna 7
     * restar(5, 10) retorna -5
     */
    public int restar(int a, int b) {
        return a - b;
    }

    /**
     * Multiplica dos números enteros.
     * 
     * <p>Calcula el producto de dos números enteros. El resultado será cero
     * si cualquiera de los operandos es cero.</p>
     * 
     * @param a el primer factor
     * @param b el segundo factor
     * @return el producto de a y b
     * 
     * @example
     * multiplicar(4, 5) retorna 20
     * multiplicar(-3, 4) retorna -12
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Divide dos números enteros con división entera.
     * 
     * <p>Realiza una división entera (sin decimales) del dividendo entre el divisor.
     * Se lanza una excepción si se intenta dividir entre cero.</p>
     * 
     * @param a el dividendo (número a ser dividido)
     * @param b el divisor (número por el cual se divide)
     * @return el cociente de la división a / b
     * 
     * @throws ArithmeticException si el divisor {@code b} es cero
     * 
     * @example
     * dividir(10, 2) retorna 5
     * dividir(7, 2) retorna 3 (división entera)
     * dividir(10, 0) lanza ArithmeticException
     */
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }

    /**
     * Calcula el módulo (resto) de la división de dos números.
     * 
     * <p>Retorna el residuo de la división entera del dividendo entre el divisor.
     * Se lanza una excepción si se intenta calcular el módulo con divisor cero.</p>
     * 
     * @param a el dividendo
     * @param b el divisor
     * @return el módulo (resto) de a % b
     * 
     * @throws ArithmeticException si el divisor {@code b} es cero
     * 
     * @example
     * modulo(10, 3) retorna 1
     * modulo(7, 4) retorna 3
     * modulo(10, 0) lanza ArithmeticException
     * 
     * @see #dividir(int, int)
     */
    public int modulo(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede calcular el módulo con divisor cero");
        }
        return a % b;
    }

    /**
     * Calcula la potencia de un número (base elevada a un exponente).
     * 
     * <p>Realiza el cálculo de base<sup>exponente</sup>. El resultado se convierte
     * a {@code int} usando casting.</p>
     * 
     * <p>Casos especiales:</p>
     * <ul>
     *     <li>Cualquier número elevado a 0 es 1 (excepto 0<sup>0</sup> = 1)</li>
     *     <li>Cualquier número elevado a 1 es el mismo número</li>
     *     <li>0 elevado a cualquier número positivo es 0</li>
     * </ul>
     * 
     * @param base el número base
     * @param exponente el exponente (potencia)
     * @return el resultado de base elevado a exponente
     * 
     * @example
     * potencia(2, 3) retorna 8
     * potencia(5, 0) retorna 1
     * potencia(3, 4) retorna 81
     * 
     * @see Math#pow(double, double)
     */
    public int potencia(int base, int exponente) {
        return (int) Math.pow(base, exponente);
    }

    /**
     * Calcula el valor absoluto de un número entero.
     * 
     * <p>Retorna el valor positivo del número, independientemente de su signo.
     * El valor absoluto de un número negativo es su equivalente positivo,
     * y el valor absoluto de un número positivo es él mismo.</p>
     * 
     * @param numero el número del cual calcular el valor absoluto
     * @return el valor absoluto de {@code numero}
     * 
     * @example
     * valorAbsoluto(5) retorna 5
     * valorAbsoluto(-5) retorna 5
     * valorAbsoluto(0) retorna 0
     * 
     * @see Math#abs(int)
     */
    public int valorAbsoluto(int numero) {
        return Math.abs(numero);
    }
}
