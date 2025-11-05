package com.manya.polimorfismo;

public class Hipopótamo extends Animal {
    
    public Hipopótamo() {
    
    }
    
    public Hipopótamo(String foto, String comida, boolean hambriento, String ubicación, String límites) {
        super(foto, comida, hambriento, ubicación, límites);
    }
    
    public void comer() {
        System.out.println("Hipopótamo comiendo carnecita");
    }
    
    public void dormir() {
        System.out.println("Hipopótamo durmiendo");
    }
    
    public void vagar() {
        System.out.println("Hipopótamo vagando sigilosamente");
    }
    
}
