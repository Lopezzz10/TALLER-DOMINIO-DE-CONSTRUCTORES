package com.krekedev;

public class TestRectangulo {

	public static void main(String[] args) {
		Rectangulo r1 = new Rectangulo(4, 5);
		System.out.println("Base y altura rectangulo 1: " + r1.getBase() + ", " + r1.getAltura());

		int resultadoArea;
		resultadoArea = r1.calcularArea();
		System.out.println("resultado: " + resultadoArea);

		double resultadoPerimetro;
		resultadoPerimetro = r1.calcularPerimetro();
		System.out.println("resultado perimetro rectangulo 1: " + resultadoPerimetro);

		Rectangulo r2 = new Rectangulo(2, 8);
		System.out.println("Base y altura rectangulo 2: " + r2.getBase() + ", " + r2.getAltura());

		int resultadoArea2;
		resultadoArea2 = r2.calcularArea();
		System.out.println("resultado rectangulo 2 : " + resultadoArea2);

		double resultadoPerimetro2;
		resultadoPerimetro2 = r2.calcularPerimetro();
		System.out.println("resultado perimetro rectangulo 2: " + resultadoPerimetro2);
	}
}