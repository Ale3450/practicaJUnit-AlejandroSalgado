/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.dam.practicajunit;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author jandr
 */
public class CirculoTest {

    @Test
    public void testConstructorVacio() {
        Circulo miCirculo = new Circulo();
        assertEquals(0.0, miCirculo.getRadio());
    }

    @Test
    public void testGetRadio() {
        Circulo miCirculo = new Circulo(5.0);
        assertEquals(5.0, miCirculo.getRadio());
    }

    @Test
    public void testSetRadio() {
        Circulo miCirculo = new Circulo();
        miCirculo.setRadio(10.0);
        assertEquals(10.0, miCirculo.getRadio());
    }

    @Test
    public void testCalcularArea() {
        Circulo miCirculo = new Circulo(1.0);
        assertEquals(Math.PI, miCirculo.calcularArea(), 0);
    }

    @Test
    public void testCalcularPerimetro() {
        Circulo miCirculo = new Circulo(2.0);
        assertEquals(12.56, miCirculo.calcularPerimetro(), 0.01);
    }

    @Test
    public void testMostrarRadio() {
        Circulo miCirculo = new Circulo(4.0);
        assertEquals(4.0, Circulo.mostrarRadio(miCirculo), 0);
    }

    @Test
    public void testMayorCirculo() {
        Circulo c1 = new Circulo(8.0);
        Circulo c2 = new Circulo(4.0);
        Circulo resultado = Circulo.mayorCirculo(c1, c2);
        assertEquals(c1, resultado, "El círculo mayor debería ser c1");
    }

}
