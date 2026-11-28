package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Rectangulo;

public class TestPerimetro {

	public static void main(String[] args) {
		
		Cuadrado cuadrado = new Cuadrado("Cuadrado", "Verde", 5);
		
		Rectangulo rectangulo = new Rectangulo("Rectangulo", "Azul", 2, 5);
		
		System.out.println("Perímetro: " + cuadrado.calcularPerimetro());
		System.out.println("Perímetro: " + rectangulo.calcularPerimetro());

	}

}
