<table style="width: 100%; text-align: center;">
  <tr>
    <td><img src="../Imagens/logo-ifs-micro.png" alt="Logo IFS" width="100%"></td>
    <td width="90%">
      <strong>Instituto Federal de Sergipe</strong><br>
      Disciplina de Programação I<br>
      Prof. Francisco Rodrigues
    </td>
  </tr>
  <tr><td colspan="2"><h2>Revisão de POO</h2></td></tr>
</table>




# 🚀 Atividade de Nivelamento: Sistema Multi-Calculadora (POO)

## 🎯 Objetivo
Avaliar o domínio dos pilares da **Programação Orientada a Objetos (POO)** em Java, como **Interfaces**, **Polimorfismo**, **Encapsulamento** e o uso de **Coleções**. 
Esta atividade serve como base para entender como o **Spring Boot** gerencia diferentes implementações de um mesmo serviço.

## 📋 Projeto
Desenvolver um motor de cálculos modular onde o usuário escolhe o tipo de calculadora no início. A comunicação entre a classe principal e as calculadoras deve ser feita estritamente através da interface, garantindo o desacoplamento.

O programa deve ser capaz de alternar entre diferentes tipos de calculadoras (estratégias) de forma transparente. A classe principal (`Main`) não deve conhecer as regras internas de cada cálculo, apenas as capacidades definidas pela interface.

## 🛠️ Requisitos

1. **A Classe de Apoio `Operacao`**:
   Crie um **Record** (ou classe imutável) para representar as opções:
   - `String` texto: Descrição da operação (ex: "Soma").
   - `int` valor: O código numérico da operação (ex: 1).

2. **A Interface `ICalculadora`**:
   Deve seguir este contrato rigoroso:
   - `void adicionarElemento1(Object valor)`
   - `void adicionarElemento2(Object valor)`
   - `Object calcular(Operacao operacao)`: Retorna `Object`, permitindo flexibilidade no resultado.
   - `List<Operacao> listarOperacoes()`: Retorna uma lista imutável com as operações disponíveis.

3. **Implementações Obrigatórias**:
   - **Calculadora Convencional**: Trabalha com números. Retorna um `Double`.
   - **Calculadora de Temperatura**: Converte escalas $^\circ C$, $^\circ F$ e $K$. Retorna uma `String` formatada (ex: "32.00 °F").
   - **Calculadora de Datas**: Calcula períodos. Retorna uma `String` ou um `Long` representando os dias de diferença.

4. **A Classe Principal (`Main`)**:
   - Deve permitir ao usuário escolher a calculadora.
   - Deve percorrer a lista retornada por `listarOperacoes()` para exibir o menu dinamicamente.
   - Deve exibir o resultado final usando o `toString()` do objeto retornado pelo método `calcular`.

---

## 💡 Dicas de Implementação

- Tente utilizar o método `List.of()` para garantir que a lista de operações seja imutável;
- Utilize `switch expressions` para tornar o método `calcular` mais limpo.**
- <details>
  <summary>🌡️ Fórmulas de Conversão</summary>

  Para a calculadora de temperatura, utilize as seguintes definições:
  
  * **Celsius para Fahrenheit:** $F = (C \times 1.8) + 32$
  * **Celsius para Kelvin:** $K = C + 273.15$
  * **Fahrenheit para Kelvin:** $K = (F - 32) \times \frac{5}{9} + 273.15$
</details>

---

## 🧪 Testes Automatizados (JUnit 5)

Para rodar estes testes, certifique-se de ter o **JUnit 5** no classpath do seu projeto (via Maven ou Gradle).

Clique abaixo para ver o Gabarito de Testes
<details>
  <summary>Testando a Calculadora Convencional</summary>

```java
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
```
</details>
<details>
  <summary>Testando a Calculadora de Temperatura</summary>

```java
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
```
</details>

## 📦 Processo de entrega

Criar um repositório no GitHub contendo todos os artefatos necessários.

Criar um arquivo README.md contendo as informações necessárias para inicializar o serviço e como utilizá-lo.

## 📅 Prazo:

    Data: 



