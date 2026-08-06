package com.krekedev;

public class TestCuadrado {

	public static void main(String[] args) {
		Cuadrado c1 = new Cuadrado(4);
		System.out.println("Lado cuadrado 1: " + c1.getLado());

		double resultadoArea1;
		resultadoArea1 = c1.calcularArea();
		System.out.println("resultado area cuadrado 1: " + resultadoArea1);

		double resultadoPerimetro1;
		resultadoPerimetro1 = c1.calcularPerimetro();
		System.out.println("resultado perimetro cuadrado 1: " + resultadoPerimetro1);

		Cuadrado c2 = new Cuadrado(6);
		System.out.println("Lado cuadrado 2: " + c2.getLado());

		double resultadoArea2;
		resultadoArea2 = c2.calcularArea();
		System.out.println("resultado area cuadrado 2: " + resultadoArea2);

		double resultadoPerimetro2;
		resultadoPerimetro2 = c2.calcularPerimetro();
		System.out.println("resultado perimetro cuadrado 2: " + resultadoPerimetro2);

		Cuadrado c3 = new Cuadrado(9);
		System.out.println("Lado cuadrado 3: " + c3.getLado());

		double resultadoArea3;
		resultadoArea3 = c3.calcularArea();
		System.out.println("resultado area cuadrado 3: " + resultadoArea3);

		double resultadoPerimetro3;
		resultadoPerimetro3 = c3.calcularPerimetro();
		System.out.println("resultado perimetro cuadrado 3: " + resultadoPerimetro3);
	}
}