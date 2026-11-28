package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Hexagono;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Triangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestGraficar {

	public static void main(String[] args) {

		Graficador graficador = new Graficador();

		Figura figura = new Cuadrado("Figura", "Verde", 9);

		Figura cuadrado = new Cuadrado("Cuadrado", "Naranja", 7);

		Figura rectangulo = new Rectangulo("Rectangulo", "Azul", 6, 5);
		
		Figura trianguloRectangulo = new TrianguloRectangulo("Triangulo Rectangulo", "Amarillo", 4, 8);
		
		Figura triangulo = new Triangulo("Triangulo", "Marrón", 3, 5, 7);
		
		Figura hexagono = new Hexagono("Hexagono", "Blanco", 2);
		
		graficador.graficar(figura);
		graficador.graficar(cuadrado);
		graficador.graficar(rectangulo);
		graficador.graficar(trianguloRectangulo);
		graficador.graficar(triangulo);
		graficador.graficar(hexagono);

	}

}
