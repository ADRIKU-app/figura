package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Graficador;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.TrianguloRectangulo;

public class TestGraficar {

	public static void main(String[] args) {

		Graficador graficador = new Graficador();

		Figura figura = new Figura("Figura", "Verde");

		Figura cuadrado = new Cuadrado("Cuadrado", "Naranja", 7);

		Figura rectangulo = new Rectangulo("Rectangulo", "Azul", 6, 5);
		
		Figura trianguloRectangulo = new TrianguloRectangulo("Triangulo Rectangulo", "Amarillo", 4, 8);
		
		graficador.graficar(figura);
		graficador.graficar(cuadrado);
		graficador.graficar(rectangulo);
		graficador.graficar(trianguloRectangulo);

	}

}
