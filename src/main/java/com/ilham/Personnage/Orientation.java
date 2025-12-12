package com.ilham.Personnage;

public class Orientation {
    String orient;
    public Orientation(){
        orient="Nord";
    }
public String tourner(int nb){
       if(nb==1)return "EST";
       if(nb==2)return "SUD";
    if(nb==3)return "OUEST";
    if(nb==4)return "NORD";
  return "";
    }
}
