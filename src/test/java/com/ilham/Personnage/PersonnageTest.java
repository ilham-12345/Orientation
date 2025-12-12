package com.ilham.Personnage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonnageTest {
   Orientation monPersonnage ;
   /*
   1.	tourner(1) : NORD → EST
   2.	tourner(2) : NORD → SUD
   3.	tourner(3) : NORD → OUEST
   4.	tourner(4) : NORD → NORD (cycle complet)
   5.	Plusieurs tours : tourner(7) = tourner(7 % 4) = tourner(3) → OUEST
   6.	tourner(0) : orientation ne change pas
    */
   @Test
   public void TestTourner1fois(){
       String result = monPersonnage.tourner(1);
       assertEquals("EST", result, "retourne1 fois  : EST");
   }
    @Test
    public void TestTourner2fois(){
        String result = monPersonnage.tourner(2);
        assertEquals("SUD", result, "retourne2 fois  : SUD");
    }
    @Test
    public void TestTourner3fois(){
        String result = monPersonnage.tourner(3);
        assertEquals("OUEST", result, "retourne3 fois  :OUEST");
    }
    @Test
    public void TestTourner4fois(){
        String result = monPersonnage.tourner(4);
        assertEquals("NORD", result, "retourne4 fois:NORD");
}
    @BeforeEach
    void setUp() {
        monPersonnage=new Orientation();
    }
    @AfterEach
    void tearDown() {
        monPersonnage=null;
    }
}

