package com.Testing;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.boot.test.context.SpringBootTest;

import com.Controller.Calculator;

@SpringBootTest
public class CalculatorTesting {

	private static Calculator cal;

	@BeforeAll
	public static void CalculatorTesting() {

		cal = new Calculator();

	}

	@Test
	public void testAddition() {


		int result = cal.addition(50, 20);

		assertEquals(70, result);

	}

	@Test
	public void testMultiplication() {
		int result = cal.multiplication(10, 20);

		assertEquals(200, result);

	}

}
