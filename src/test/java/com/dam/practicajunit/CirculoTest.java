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
    public void testMostrarRadio() {
        Circulo miCirculo=new Circulo(5.0);
        miCirculo.setRadio(10.00); 
        assertEquals(10.00,miCirculo.getRadio());
    }
    
}
