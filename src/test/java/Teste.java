import org.example.DescontoService;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class Teste {

    DescontoService desconto = new DescontoService();
    @Test
    public void testVinteReais() {
        double result = desconto.calcularDesconto(80);
        assertEquals(4.0, result, 0.0001);
    }

    @Test
    public void testDuzentosReais() {
        double result = desconto.calcularDesconto(200);
        assertEquals(20.0, result, 0.0001);
    }

    @Test
    public void testQuinhentosReais() {
        double result = desconto.calcularDesconto(500);
        assertEquals(50.0, result, 0.0001);
    }

    @Test
    public void testNumNegativo() {
        double result = desconto.calcularDesconto(-50);
        assertEquals(0.0, result, 0.0001);
    }

    @Test
    public void testMilReais() {
        double result = desconto.calcularDesconto(1000);
        assertEquals(200.0, result, 0.0001);
    }
}