package com.manya.clasesAbstractas;

public class Animal {
	private String foto;
	private String comida;
	private boolean hambriento;
	private String ubicación;
	private String límites;
	
	public Animal() {
		
	}
	
	public Animal(String foto, String comida, boolean hambriento, String ubicación, String límites) {
		this.foto = foto;
		this.comida = comida;
		this.hambriento = hambriento;
		this.ubicación = ubicación;
		this.límites = límites;
	}
	public String getFoto() {
		return this.foto;
	}
	public void setFoto(String foto) {
		this.foto = foto;
	}
	public String getComida() {
		return this.comida;
	}
	public void setComida(String comida) {
		this.comida = comida;
	}
	public boolean isHambriento() {
		return this.hambriento;
	}
	public void setHambriento(boolean hambriento) {
		this.hambriento = hambriento;
	}
	public String getUbicación() {
		return this.ubicación;
	}
	public void setUbicación(String ubicación) {
		this.ubicación = ubicación;
	}
	public String getLímites() {
		return this.límites;
	}
	public void setLímites(String límites) {
		this.límites = límites;
	}
	
	public void hacerRuido() {
		System.out.println("Animal haciendo ruido");
	}
	
	public void comer() {
		System.out.println("Animal comiendo");
	}
	
	public void dormir() {
		System.out.println("Animal durmiendo");
	}
	
	public void vagar() {
		System.out.println("Animal vagando");
	}
	
	

}
