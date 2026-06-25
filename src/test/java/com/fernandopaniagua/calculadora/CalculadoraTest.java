package com.fernandopaniagua.calculadora;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Suite de pruebas unitarias para la clase {@link Calculadora}.
 * 
 * <p>Esta clase contiene pruebas exhaustivas para todas las operaciones matemáticas
 * proporcionadas por la clase Calculadora, incluyendo casos positivos y negativos.</p>
 * 
 * <p>Las pruebas cubren:</p>
 * <ul>
 *     <li>Operaciones básicas: suma, resta, multiplicación, división</li>
 *     <li>Operaciones avanzadas: módulo, potencia, valor absoluto</li>
 *     <li>Casos edge: cero, números negativos, números grandes</li>
 *     <li>Manejo de excepciones: división y módulo entre cero</li>
 *     <li>Pruebas parametrizadas para múltiples escenarios</li>
 * </ul>
 * 
 * <p>Objetivo de cobertura: &gt;80% de cobertura de código.</p>
 * 
 * @author Fernando Paniagua
 * @version 1.0
 * @since 1.0
 * @see Calculadora
 */
@DisplayName("Pruebas unitarias de la clase Calculadora")
public class CalculadoraTest {

    /** Instancia de la clase Calculadora bajo prueba. */
    private Calculadora calculadora;

    /**
     * Inicializa la instancia de Calculadora antes de cada prueba.
     * 
     * <p>Se ejecuta antes de cada método de prueba para garantizar que cada
     * prueba trabaje con una instancia nueva y limpia de Calculadora.</p>
     */
    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }

    // ============ PRUEBAS PARA SUMA ============
    
    /**
     * Prueba de suma con números positivos.
     * 
     * <p>Verifica que la suma de dos números positivos produce el resultado correcto.</p>
     */
    @Test
    @DisplayName("Suma: números positivos")
    void testSumarPositivos() {
        assertEquals(5, calculadora.sumar(2, 3));
        assertEquals(100, calculadora.sumar(50, 50));
    }

    /**
     * Prueba de suma con números negativos.
     */
    @Test
    @DisplayName("Suma: números negativos")
    void testSumarNegativos() {
        assertEquals(-5, calculadora.sumar(-2, -3));
    }

    /**
     * Prueba de suma con números de signos mixtos (positivo y negativo).
     */
    @Test
    @DisplayName("Suma: número positivo y negativo")
    void testSumarMixto() {
        assertEquals(1, calculadora.sumar(5, -4));
        assertEquals(-1, calculadora.sumar(-5, 4));
    }

    /**
     * Prueba de suma incluyendo cero.
     */
    @Test
    @DisplayName("Suma: con cero")
    void testSumarConCero() {
        assertEquals(5, calculadora.sumar(5, 0));
        assertEquals(0, calculadora.sumar(0, 0));
    }

    // ============ PRUEBAS PARA RESTA ============
    
    /**
     * Prueba de resta con números positivos.
     */
    @Test
    @DisplayName("Resta: números positivos")
    void testRestarPositivos() {
        assertEquals(2, calculadora.restar(5, 3));
        assertEquals(50, calculadora.restar(100, 50));
    }

    /**
     * Prueba de resta con números negativos.
     */
    @Test
    @DisplayName("Resta: números negativos")
    void testRestarNegativos() {
        assertEquals(1, calculadora.restar(-2, -3));
    }

    /**
     * Prueba de resta con números de signos mixtos.
     */
    @Test
    @DisplayName("Resta: número positivo menos negativo")
    void testRestarMixto() {
        assertEquals(9, calculadora.restar(5, -4));
        assertEquals(-9, calculadora.restar(-5, 4));
    }

    /**
     * Prueba de resta incluyendo cero.
     */
    @Test
    @DisplayName("Resta: con cero")
    void testRestarConCero() {
        assertEquals(5, calculadora.restar(5, 0));
        assertEquals(-5, calculadora.restar(0, 5));
        assertEquals(0, calculadora.restar(0, 0));
    }


    // ============ PRUEBAS PARA MULTIPLICACIÓN ============
    
    /**
     * Prueba de multiplicación con números positivos.
     */
    @Test
    @DisplayName("Multiplicación: números positivos")
    void testMultiplicarPositivos() {
        assertEquals(6, calculadora.multiplicar(2, 3));
        assertEquals(100, calculadora.multiplicar(10, 10));
    }

    /**
     * Prueba de multiplicación con números negativos.
     */
    @Test
    @DisplayName("Multiplicación: números negativos")
    void testMultiplicarNegativos() {
        assertEquals(6, calculadora.multiplicar(-2, -3));
    }

    /**
     * Prueba de multiplicación con números de signos mixtos.
     */
    @Test
    @DisplayName("Multiplicación: positivo por negativo")
    void testMultiplicarMixto() {
        assertEquals(-6, calculadora.multiplicar(2, -3));
        assertEquals(-6, calculadora.multiplicar(-2, 3));
    }

    /**
     * Prueba de multiplicación por cero.
     */
    @Test
    @DisplayName("Multiplicación: por cero")
    void testMultiplicarPorCero() {
        assertEquals(0, calculadora.multiplicar(5, 0));
        assertEquals(0, calculadora.multiplicar(0, 5));
        assertEquals(0, calculadora.multiplicar(0, 0));
    }

    /**
     * Prueba de multiplicación por uno.
     */
    @Test
    @DisplayName("Multiplicación: por uno")
    void testMultiplicarPorUno() {
        assertEquals(5, calculadora.multiplicar(5, 1));
        assertEquals(-5, calculadora.multiplicar(-5, 1));
    }



    // ============ PRUEBAS PARA DIVISIÓN ============
    
    /**
     * Prueba de división con números positivos.
     */
    @Test
    @DisplayName("División: números positivos")
    void testDividirPositivos() {
        assertEquals(2, calculadora.dividir(6, 3));
        assertEquals(5, calculadora.dividir(10, 2));
    }

    /**
     * Prueba de división con números negativos.
     */
    @Test
    @DisplayName("División: números negativos")
    void testDividirNegativos() {
        assertEquals(2, calculadora.dividir(-6, -3));
    }

    /**
     * Prueba de división con números de signos mixtos.
     */
    @Test
    @DisplayName("División: positivo entre negativo")
    void testDividirMixto() {
        assertEquals(-2, calculadora.dividir(6, -3));
        assertEquals(-2, calculadora.dividir(-6, 3));
    }

    /**
     * Prueba de división cuando el dividendo es cero.
     */
    @Test
    @DisplayName("División: cero entre número")
    void testDividirCero() {
        assertEquals(0, calculadora.dividir(0, 5));
    }

    /**
     * Prueba de división entre 1.
     */
    @Test
    @DisplayName("División: entre 1")
    void testDividirEntre1() {
        assertEquals(5, calculadora.dividir(5, 1));
        assertEquals(-5, calculadora.dividir(-5, 1));
    }

    /**
     * Prueba que verifica que la división entre cero lanza una excepción.
     */
    @Test
    @DisplayName("División: entre cero lanza excepción")
    void testDividirEntreCeroLanzaExcepcion() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, 
                () -> calculadora.dividir(10, 0));
        assertEquals("No se puede dividir entre cero", exception.getMessage());
    }

    /**
     * Prueba que verifica que la división de cero entre cero lanza una excepción.
     */
    @Test
    @DisplayName("División: entre cero con dividendo cero")
    void testDividirCeroEntreCero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, 
                () -> calculadora.dividir(0, 0));
        assertEquals("No se puede dividir entre cero", exception.getMessage());
    }

    // ============ PRUEBAS PARA MÓDULO ============
    
    /**
     * Prueba de módulo con números positivos.
     */
    @Test
    @DisplayName("Módulo: números positivos")
    void testModuloPositivos() {
        assertEquals(1, calculadora.modulo(7, 3));
        assertEquals(2, calculadora.modulo(10, 4));
    }

    /**
     * Prueba de módulo con números negativos.
     */
    @Test
    @DisplayName("Módulo: números negativos")
    void testModuloNegativos() {
        assertEquals(-1, calculadora.modulo(-7, 3));
        assertEquals(1, calculadora.modulo(7, -3));
    }

    /**
     * Prueba de módulo cuando el dividendo es cero.
     */
    @Test
    @DisplayName("Módulo: cero como dividendo")
    void testModuloCeroDividendo() {
        assertEquals(0, calculadora.modulo(0, 5));
    }

    /**
     * Prueba que verifica que el módulo con divisor cero lanza una excepción.
     */
    @Test
    @DisplayName("Módulo: entre cero lanza excepción")
    void testModuloEntreCeroLanzaExcepcion() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, 
                () -> calculadora.modulo(10, 0));
        assertEquals("No se puede calcular el módulo con divisor cero", exception.getMessage());
    }

    /**
     * Prueba que verifica que el módulo de cero entre cero lanza una excepción.
     */
    @Test
    @DisplayName("Módulo: entre cero con dividendo cero")
    void testModuloCeroEntreCero() {
        ArithmeticException exception = assertThrows(ArithmeticException.class, 
                () -> calculadora.modulo(0, 0));
        assertEquals("No se puede calcular el módulo con divisor cero", exception.getMessage());
    }

    /**
     * Prueba de módulo cuando un número se divide entre sí mismo.
     */
    @Test
    @DisplayName("Módulo: número entre sí mismo")
    void testModuloEntreSimismo() {
        assertEquals(0, calculadora.modulo(5, 5));
    }

    // ============ PRUEBAS PARA POTENCIA ============
    
    /**
     * Prueba de potencia con base positiva y exponente positivo.
     */
    @Test
    @DisplayName("Potencia: base positiva, exponente positivo")
    void testPotenciaPositivos() {
        assertEquals(8, calculadora.potencia(2, 3));
        assertEquals(100, calculadora.potencia(10, 2));
    }

    /**
     * Prueba que cualquier número elevado a 0 es 1.
     */
    @Test
    @DisplayName("Potencia: cualquier número elevado a 0")
    void testPotenciaExponenteCero() {
        assertEquals(1, calculadora.potencia(5, 0));
        assertEquals(1, calculadora.potencia(-5, 0));
        assertEquals(1, calculadora.potencia(0, 0));
    }

    /**
     * Prueba que un número elevado a 1 es el mismo número.
     */
    @Test
    @DisplayName("Potencia: número elevado a 1")
    void testPotenciaExponente1() {
        assertEquals(5, calculadora.potencia(5, 1));
        assertEquals(-5, calculadora.potencia(-5, 1));
    }

    /**
     * Prueba que 1 elevado a cualquier número es 1.
     */
    @Test
    @DisplayName("Potencia: base 1")
    void testPotenciaBase1() {
        assertEquals(1, calculadora.potencia(1, 100));
    }

    /**
     * Prueba de potencia con base -1.
     */
    @Test
    @DisplayName("Potencia: base -1")
    void testPotenciaBaseMenos1() {
        assertEquals(-1, calculadora.potencia(-1, 3));
        assertEquals(1, calculadora.potencia(-1, 2));
    }

    /**
     * Prueba que 0 elevado a cualquier número positivo es 0.
     */
    @Test
    @DisplayName("Potencia: base 0")
    void testPotenciaBaseCero() {
        assertEquals(0, calculadora.potencia(0, 5));
    }

    /**
     * Prueba de potencia con números grandes.
     */
    @Test
    @DisplayName("Potencia: números grandes")
    void testPotenciaGrandes() {
        assertEquals(1024, calculadora.potencia(2, 10));
    }


    // ============ PRUEBAS PARA VALOR ABSOLUTO ============
    
    /**
     * Prueba que el valor absoluto de un número positivo es el mismo número.
     */
    @Test
    @DisplayName("Valor absoluto: número positivo")
    void testValorAbsolutoPositivo() {
        assertEquals(5, calculadora.valorAbsoluto(5));
    }

    /**
     * Prueba que el valor absoluto de un número negativo es su opuesto positivo.
     */
    @Test
    @DisplayName("Valor absoluto: número negativo")
    void testValorAbsolutoNegativo() {
        assertEquals(5, calculadora.valorAbsoluto(-5));
    }

    /**
     * Prueba que el valor absoluto de cero es cero.
     */
    @Test
    @DisplayName("Valor absoluto: cero")
    void testValorAbsolutoCero() {
        assertEquals(0, calculadora.valorAbsoluto(0));
    }

    /**
     * Prueba de valor absoluto con números grandes.
     */
    @Test
    @DisplayName("Valor absoluto: números grandes")
    void testValorAbsolutoGrandes() {
        assertEquals(1000000, calculadora.valorAbsoluto(1000000));
        assertEquals(1000000, calculadora.valorAbsoluto(-1000000));
    }


}
