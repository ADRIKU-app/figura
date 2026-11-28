package com.krakedev.figuras;

public class Triangulo extends Figura {
	
	private int lado;
	private int base;
	private int altura;

	public Triangulo(String nombre, String color, int lado, int base, int altura) {

		super(nombre, color);
		this.lado = lado;
		this.base = base;
		this.altura = altura;

	}

	@Override
	public String toString() {

		return super.toString();

	}
	
	@Override
	public int calcularPerimetro() {
		
		return 3 * lado;
		
	}
	
	@Override
	public double calcularArea() {
		
		return (base * altura) / 2.0;
		
	}

}
