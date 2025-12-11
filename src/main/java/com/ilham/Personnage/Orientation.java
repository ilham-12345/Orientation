package com.ilham.Personnage;

public class Orientation {
    String orient;
    public Orientation(){
        orient="Nord";
    }
    public String tourner(int nb){
        if(nb>3) return "NORD";
        else if(nb>2) return "OUEST";
        else if(nb>1)return "SUD";
        return "EST";
    }
}
