package com.ilham.Personnage;

public class Orientation {
    String orient;
    public Orientation(){
        orient="Nord";
    }
    public String tourner(int nb){
        if(nb==1) return "EST";
        return "SUD";
    }
}
