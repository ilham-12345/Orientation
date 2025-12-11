package com.ilham.Personnage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PersonnageTest {
   Orientation monPersonnage ;
   /* TestTourner1fois()->"est"
   TestTourner2fois()->"sud"
   TestTourner3fois()->"ouest"
   TestTourner4fois()->"nord"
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
        assertEquals("NORD", result, "retourne4 fois  :NORD");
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

