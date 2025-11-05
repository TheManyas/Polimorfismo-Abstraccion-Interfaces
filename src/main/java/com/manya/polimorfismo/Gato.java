package com.manya.polimorfismo;

public class Gato extends Animal {
    public Gato(String foto, String comida, boolean hambriento, String ubicacion, String limites) {
        super(foto, comida, hambriento, ubicacion, limites);
    }
    public Gato() {
    }
    @Override
    public void comer() {
        System.out.println("Gato comiendo");
    }
    @Override
    public void dormir() {
        System.out.println("Gato durmiendo");
    }
    public void vagar(){
        System.out.println("Gato Vagando");
    }
}
