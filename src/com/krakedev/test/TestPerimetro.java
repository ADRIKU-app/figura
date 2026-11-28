package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Rectangulo;

public class TestPerimetro {

	public static void main(String[] args) {

		Figura cuadrado = new Cuadrado("Cuadrado", "Verde", 5);

		Figura rectangulo = new Rectangulo("Rectangulo", "Azul", 2, 5);

		System.out.println("Perímetro: " + cuadrado.calcularPerimetro());
		System.out.println("Perímetro: " + rectangulo.calcularPerimetro());

	}

}
