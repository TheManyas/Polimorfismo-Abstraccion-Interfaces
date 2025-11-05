package com.manya.interfaces;

public class PruebaInterfaces2 {
	public static void main(String[] args) {
		Perro perro1 = new Perro();
		Gato gato1 = new Gato();
		Perro perro2 = new Perro();
		Gato gato2 = new Gato();
		
		perro1.serAmigable();
		gato1.jugar();
		perro2.jugar();
		perro2.comer();
		gato2.serAmigable();
		gato2.comer();
	}
}
