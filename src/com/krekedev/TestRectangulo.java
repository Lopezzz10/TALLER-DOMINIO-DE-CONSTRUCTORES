package com.krekedev;

public class TestRectangulo {

	public static void main(String[] args) {
		Rectangulo r1 = new Rectangulo();
		System.out.println("Base y altura por defecto rectangulo 1: " + r1.getBase() + ", " + r1.getAltura());
		r1.setAltura(5);
		r1.setBase(4);
		System.out.println("Base y altura actualizadas rectangulo 1: " + r1.getBase() + ", " + r1.getAltura());

		int resultadoArea;
		resultadoArea = r1.calcularArea();
		System.out.println("resultado: " + resultadoArea);

		double resultadoPerimetro;
		resultadoPerimetro = r1.calcularPerimetro();
		System.out.println("resultado perimetro rectangulo 1: " + resultadoPerimetro);

		Rectangulo r2 = new Rectangulo();
		System.out.println("Base y altura por defecto rectangulo 2: " + r2.getBase() + ", " + r2.getAltura());
		r2.setAltura(8);
		r2.setBase(2);
		System.out.println("Base y altura actualizadas rectangulo 2: " + r2.getBase() + ", " + r2.getAltura());

		int resultadoArea2;
		resultadoArea2 = r2.calcularArea();
		System.out.println("resultado rectangulo 2 : " + resultadoArea2);

		double resultadoPerimetro2;
		resultadoPerimetro2 = r2.calcularPerimetro();
		System.out.println("resultado perimetro rectangulo 2: " + resultadoPerimetro2);
	}
}