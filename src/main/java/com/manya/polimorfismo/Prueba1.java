package com.manya.polimorfismo;

public class Prueba1 {
    public static void main(String[] args) {
        Veterinario veterinario = new Veterinario("Manuel");
        
        Animal perro = new Perro();
        Animal gato = new Gato();
        Veterinario veterinario1 = new Veterinario("Maria");
        Animal[] animales = {perro,gato};
        for (Animal a: animales) {
           a.comer();
            veterinario.alimentarAnimal(a);
           
        }
    }
}
