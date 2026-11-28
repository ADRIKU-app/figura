package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

	public static void main(String[] args) {
		
		Figura figura1 = new Cuadrado("Cuadrado", "Azul", 2);
		
//		figura1.setNombre("Figura");
//		figura1.setColor("Azul");
		
		System.out.println(figura1);
		
		Cuadrado cuadrado1 = new Cuadrado("Cuadrado", "Verde", 4);
		
//		cuadrado1.setNombre("Cuadrado");
//		cuadrado1.setColor("Verde");
		
		System.out.println(cuadrado1);
		
		Triangulo triangulo1 = new Triangulo("Triangulo", "Amarillo", 3, 5, 7);
		
//		triangulo1.setNombre("Triangulo");
//		triangulo1.setColor("Amarillo");
		
		System.out.println(triangulo1);

	}

}
