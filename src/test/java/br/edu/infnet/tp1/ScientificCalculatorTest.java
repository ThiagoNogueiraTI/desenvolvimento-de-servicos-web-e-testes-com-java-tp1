package br.edu.infnet.tp1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ScientificCalculatorTest {
private ScientificCalculator scientificCalculator;
	
	@BeforeEach
	void setup() {
		scientificCalculator = new ScientificCalculator();
	}
	
	//Equações Básicas
	
	@Test
	void deveCalcularSomaCorretamenteEntreDoisNumeros() {
		//Nome do teste dizendo o que ele deve fazer
		//Arrange
		double valorEsperado = 3;
		
		//Act
		double valorAtual = scientificCalculator.add(1, 2);
		
		//Assert
		assertEquals(valorEsperado, valorAtual);
		
	}
	
	@Test
	void deveCalcularSubtracaoCorretamenteEntreDoisNumeros() {
		
		//Arrange (setup)
		double valorEsperado = 1;
		
		//Act (execution)
		double valorAtual = scientificCalculator.subtract(2, 1);
		
		//Assert (assertion)
		assertEquals(valorEsperado, valorAtual);
		
	}

	
	@Test
	void deveLancarExcecaoQuandoDivisaoPorZero() {
		//Nome do teste dizendo o que ele deve fazer
		//Arrange
		String mensagemEsperada = "Division by zero";
		
		//Act
		IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, 
			() -> {scientificCalculator.divide(5, 0);},
			"Deve lançar IllegalArgumentException para divisão por zero"
			);
		
		//Assert
		assertEquals(mensagemEsperada, excecao.getMessage());
	}
	
	//Raiz Quadrada
	
	@Test
	void deveCalcularRaizQuadradaCorretamente() {

		//Arrange
		double valorEsperado = 5;
		
		//Act
		double valorAtual = scientificCalculator.squareRoot(25);
		
		//Assert
		assertEquals(valorEsperado, valorAtual, 0.001);
	}

	@Test
	void deveLancarExcecaoQuandoRaizQuadradaForNegativa() {
		
		//Arrange
		String mensagemEsperada = "Negative number";
		
		//Act
		IllegalArgumentException excecao = assertThrows(IllegalArgumentException.class, 
			() -> {scientificCalculator.squareRoot(-25);},
			"Deve lançar IllegalArgumentException para raiz negativa"
			);
		
		//Assert
		assertEquals(mensagemEsperada, excecao.getMessage());
	}
		
		
	//Logaritmo
		
	@Test
	void deveCalcularLogaritmoCorretamente() {
		
		//Arrange
		double valorEsperado = 0;
		
		//Act
		double valorAtual = scientificCalculator.log(1);
		
		//Assert
		assertEquals(valorEsperado, valorAtual, 0.001);
	}
		
	//Trigonometria
	@Test
	void deveCalcularSenoCorretamente() {
		
		//Arrange
		double valorEsperado = 1;
		
		//Act
		double valorAtual = scientificCalculator.sin(90);
		
		//Assert
		assertEquals(valorEsperado, valorAtual, 0.001);
	}
	
}


