package com.manya.interfaces;

public class Gato extends Felino implements Mascota{
	@Override
	public void serAmigable() {
		System.out.println("Gato ronroneando");
	}

	@Override
	public void jugar() {
		System.out.println("Gato jugando");
	}

	public Gato() {
		
	}

	public Gato(String foto, String comida, boolean hambriento, String ubicación, String límites) {
		super(foto, comida, hambriento, ubicación, límites);
	}
	
	public void comer() {
		System.out.println("Gato comiendo atún");
	}
	
	public void dormir() {
		System.out.println("Gato durmiendo");
	}
	
	public void vagar() {
		System.out.println("Gato vagando sigilosamente");
	}
}
