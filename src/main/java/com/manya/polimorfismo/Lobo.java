package com.manya.polimorfismo;

public class Lobo extends Animal {
    
    public Lobo() {
    
    }
    
    public Lobo(String foto, String comida, boolean hambriento, String ubicación, String límites) {
        super(foto, comida, hambriento, ubicación, límites);
    }
    
    @Override
    public void comer() {
        System.out.println("Lobo comiendo presas");
    }
    
    @Override
    public void dormir() {
        System.out.println("Lobo durmiendo");
    }
    
    @Override
    public void vagar() {
        System.out.println("Lobo vagando sigilosamente");
    }
    
    
    
}
