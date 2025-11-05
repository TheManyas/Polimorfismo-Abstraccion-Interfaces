package com.manya.polimorfismo;
import lombok.*;
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Animal {
    private String foto;
    private String comida;
    private boolean hambriento;
    private String ubicacion;
    private String limites;
    
    public void hacerRuido(){
        System.out.println("Animal haciendo ruido");
    }
    public void comer(){
        System.out.println("Animal comiendo");
    }
    public void dormir(){
        System.out.println("Animal dormiendo");
    
    }
    public void vagar(){
        System.out.println("Animal vagando");
    }
    
    
}
