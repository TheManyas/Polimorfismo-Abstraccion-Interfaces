package com.manya.polimorfismo;

public class León extends Animal{
    
    public León() {
    
    }
    
    public León(String foto, String comida, boolean hambriento, String ubicación, String límites) {
        super(foto, comida, hambriento, ubicación, límites);
    }
    
    @Override
    public void comer() {
        System.out.println("León comiendo carnecita");
    }
    
    public void dormir() {
        System.out.println("León durmiendo");
    }
    
    @Override
    public void vagar() {
        System.out.println("León vagando sigilosamente");
    }
    
}
