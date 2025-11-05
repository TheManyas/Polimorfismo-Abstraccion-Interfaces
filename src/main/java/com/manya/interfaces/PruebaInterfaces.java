package com.manya.interfaces;

public class PruebaInterfaces {
	public static void main(String[] args) {
		Mascota[] mascotas = new Mascota[4];
		mascotas[0] = new Perro();
		mascotas[1] = new Perro();
		mascotas[2] = new Gato();
		mascotas[3] = new Gato();
		
		for (int i = 0; i < mascotas.length; i++) {
			mascotas[i].jugar();
			mascotas[i].serAmigable();
		}
	}
}
