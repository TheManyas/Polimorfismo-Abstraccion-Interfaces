package com.manya.interfaces;

public class Perro extends Canino implements Mascota{
	@Override
	public void serAmigable() {
		System.out.println("Perro menea la cola");
		
	}

	@Override
	public void jugar() {
		System.out.println("Perro jugando");
	}

	public Perro() {
		
	}

	public Perro(String foto, String comida, boolean hambriento, String ubicación, String límites) {
		super(foto, comida, hambriento, ubicación, límites);
	}

	@Override
	public void comer() {
		System.out.println("Perro comiendo presas");
	}

	@Override
	public void dormir() {
		System.out.println("Perro durmiendo");
	}

	@Override
	public void vagar() {
		System.out.println("Perro vagando");
	}
	
	
}
