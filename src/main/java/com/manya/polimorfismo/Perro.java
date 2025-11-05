package com.manya.polimorfismo;

public class Perro extends Animal {
    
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
