package com.ilham.Personnage;

public class Orientation {
    String orient;
    public Orientation(){
        orient="Nord";
    }
public String tourner(int nb){
    if(nb%4==1)return "EST";
    else if(nb%4==2) return "SUD";
    else if(nb%4==3)return "OUEST";
      return "NORD";
    }
}
