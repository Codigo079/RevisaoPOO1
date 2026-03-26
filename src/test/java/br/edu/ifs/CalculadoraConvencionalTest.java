import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculadoraConvencionalTest {
    private ICalculadora calc;

    @BeforeEach
    void setup() {
        calc = new CalculadoraConvencional();
    }

    @Test
    void deveSomarDoisNumerosComSucesso() {
        calc.adicionarElemento1(10.0);
        calc.adicionarElemento2(5.0);
        Operacao opSoma = calc.listarOperacoes().get(0); 

        Object resultado = calc.calcular(opSoma);
        assertEquals(15.0, (Double) resultado);
    }

    @Test
    void deveSubtrairDoisNumerosComSucesso() {
        calc.adicionarElemento1(10.0);
        calc.adicionarElemento2(5.0);
        Operacao opSub = calc.listarOperacoes().get(1); 

        Object resultado = calc.calcular(opSub);
        assertEquals(5.0, (Double) resultado);
    }
}