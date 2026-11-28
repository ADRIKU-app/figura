package com.krakedev.figuras;

public abstract class Figura {

	private String nombre;
	private String color;

	public Figura(String nombre, String color) {
		this.nombre = nombre;
		this.color = color;
	}

	@Override
	public String toString() {
		return "Figura = Nombre: " + nombre + ", Color: " + color;
	}

	public String getNombre() {
		return nombre;
	}

	public String getColor() {
		return color;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public abstract int calcularPerimetro();

	public abstract double calcularArea();

}
