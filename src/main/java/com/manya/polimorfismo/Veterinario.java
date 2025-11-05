package com.manya.polimorfismo;

public class Veterinario {
    private String nombre;
    
    public Veterinario(String nombre) {
        this.nombre = nombre;
    }
    
    public void alimentarAnimal(Animal animal) {
        animal.comer();
    }
    
    
    
}
