/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CirculoTest {

    @Test
    public void testConstructorVacio() {
        Circulo c = new Circulo();
        assertEquals(0.0, c.getRadio());
    }

    @Test
    public void testGetRadio() {
        Circulo c = new Circulo(5);
        assertEquals(5, c.getRadio());
    }

    @Test
    public void testSetRadio() {
        Circulo c = new Circulo();
        c.setRadio(10);
        assertEquals(10, c.getRadio());
    }
    
    @Test
    public void testCalcularArea() {
    Circulo c = new Circulo(1);
    assertEquals(Math.PI, c.calcularArea(), 0.0);
}
    
    @Test
    public void testCalcularPerimetro() {
    Circulo c = new Circulo(2);
    assertEquals(2 * Math.PI * 2, c.calcularPerimetro(), 0.01);
}
    
    @Test
    public void testMostrarRadio() {
    Circulo c = new Circulo(4);
    assertEquals(4, c.getRadio());
}
    
    @Test
    public void testMayorCirculo() {
    Circulo c1 = new Circulo(8);
    Circulo c2 = new Circulo(4);

    Circulo mayor = Circulo.mayorCirculo(c1, c2);

    assertEquals(c1, mayor);
}
}