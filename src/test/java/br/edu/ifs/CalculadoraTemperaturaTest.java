import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraTemperaturaTest {
    @Test
    void deveConverterCelsiusParaFahrenheit() {
        ICalculadora calc = new CalculadoraTemperatura();
        calc.adicionarElemento1(0.0); // 0°C
        
        Operacao op = calc.listarOperacoes().stream()
                .filter(o -> o.valor() == 1)
                .findFirst().get();

        Object resultado = calc.calcular(op);
        assertEquals("32.00 °F", resultado.toString());
    }
}