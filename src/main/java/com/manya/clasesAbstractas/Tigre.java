package com.manya.clasesAbstractas;

public class Tigre extends Felino {
	
	public Tigre() {
		
	}

	public Tigre(String foto, String comida, boolean hambriento, String ubicación, String límites) {
		super(foto, comida, hambriento, ubicación, límites);
	}

	@Override
	public void comer() {
		System.out.println("Tigre comiendo carnecita");
	}

	@Override
	public void dormir() {
		System.out.println("Tigre durmiendo");
	}

	@Override
	public void vagar() {
		System.out.println("Tigre vagando sigilosamente");
	}
	
	
}
