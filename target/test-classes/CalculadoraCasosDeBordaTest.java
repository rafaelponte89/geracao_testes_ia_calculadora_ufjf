package ufjf.calculadora;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class CalculadoraCasosDeBordaTest {

    private Calculadora calculadora;

    @Before
    public void setUp() {
        calculadora = new Calculadora();
    }

    /* =======================
       SOMA — CASOS DE BORDA
       ======================= */

    @Test
    public void somaComZero() {
        assertEquals(5.5f, calculadora.somar(5.5f, 0.0f), 0.0001f);
    }

    @Test
    public void somaZeroComZero() {
        assertEquals(0.0f, calculadora.somar(0.0f, 0.0f), 0.0001f);
    }

    @Test
    public void somaOverflowPositivo() {
        float resultado = calculadora.somar(Float.MAX_VALUE, 1.0f);
        assertTrue(Float.isInfinite(resultado));
    }

    @Test
    public void somaMaxComMenosMax() {
        assertEquals(0.0f,
                calculadora.somar(Float.MAX_VALUE, -Float.MAX_VALUE),
                0.0001f);
    }

    /* =======================
       SUBTRAÇÃO — CASOS DE BORDA
       ======================= */

    @Test
    public void subtracaoPorZero() {
        assertEquals(4.0f, calculadora.subtrair(4.0f, 0.0f), 0.0001f);
    }

    @Test
    public void subtracaoMesmoNumero() {
        assertEquals(0.0f, calculadora.subtrair(7.3f, 7.3f), 0.0001f);
    }

    /* =======================
       MULTIPLICAÇÃO — CASOS DE BORDA
       ======================= */

    @Test
    public void multiplicacaoPorZero() {
        assertEquals(0.0f, calculadora.multiplicar(Float.MAX_VALUE, 0.0f), 0.0001f);
    }

    @Test
    public void multiplicacaoOverflow() {
        float resultado = calculadora.multiplicar(Float.MAX_VALUE, 2.0f);
        assertTrue(Float.isInfinite(resultado));
    }

    /* =======================
       DIVISÃO — CASOS DE BORDA
       ======================= */

    @Test
    public void divisaoPorZero() {
        float resultado = calculadora.dividir(10.0f, 0.0f);
        assertEquals(Float.POSITIVE_INFINITY, resultado, 0.0f);
    }

    @Test
    public void zeroDivididoPorZero() {
        float resultado = calculadora.dividir(0.0f, 0.0f);
        assertTrue(Float.isNaN(resultado));
    }
}
