package com.krekedev;

public class VehiculoTest {

	public static void main(String[] args) {
		Vehiculo v;
		v = new Vehiculo();

		System.out.println("Vehiculo 1 creado");
		System.out.println("anio:" + v.getAnio());
		System.out.println("marca:" + v.getMarca());
		System.out.println("modelo:" + v.getModelo());

		System.out.println("Vehiculo 1 valores asignados");

		v.setAnio("2012");
		v.setMarca("Chevrolet");
		v.setModelo("nuevo");

		System.out.println("anio:" + v.getAnio());
		System.out.println("marca:" + v.getMarca());
		System.out.println("modelo:" + v.getModelo());

		System.out.println("Vehiculo 2 creado");

		Vehiculo v2 = new Vehiculo();
		System.out.println("anio:" + v2.getAnio());
		System.out.println("marca:" + v2.getMarca());
		System.out.println("modelo:" + v2.getModelo());

		System.out.println("Vehiculo 2 valores asignados");

		v2.setAnio("2026");
		v2.setMarca("Chevrolet");
		v2.setModelo("El mas rapido");
		System.out.println("Vehiculo 2 creado");
		System.out.println("anio:" + v2.getAnio());
		System.out.println("marca:" + v2.getMarca());
		System.out.println("modelo:" + v2.getModelo());
		
		
		System.out.println("===============Vehiculo 3 valores asignados=====================");

		Vehiculo v3 = new Vehiculo("Toyota");
		System.out.println("anio:" + v3.getAnio());
		System.out.println("marca:" + v3.getMarca());
		System.out.println("modelo:" + v3.getModelo());
		
		System.out.println("===============Vehiculo 4 valores asignados=====================");

		Vehiculo v4 = new Vehiculo("Toyota","El mas chevere","2011");
		System.out.println("anio:" + v4.getAnio());
		System.out.println("marca:" + v4.getMarca());
		System.out.println("modelo:" + v4.getModelo());

	}

}