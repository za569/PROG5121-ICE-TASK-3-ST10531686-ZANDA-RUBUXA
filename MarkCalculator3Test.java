/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.markcalculator3;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Student
 */
public class MarkCalculator3Test {
    
    public MarkCalculator3Test() {
    }

    /**
     * Test of main method, of class MarkCalculator3.
     */
    @Test
    public void calculateTotal_WithValidMarks_ReturnsCorrectTotal() {
        
        MarkCalculator3 calculator = new MarkCalculator3();
        int markOne = 40;
        int markTwo = 50;
        int expectedResult = 90;
        
        int actualResult = calculator.calculateTotal(markOne, markTwo);
        
        assertEquals(expectedResult, actualResult);
    }
    
    @Test
    public void calculateAverage_WithValidMarks_ReturnsCorrectAverage() {
        
        MarkCalculator3 calculator = new MarkCalculator3();
        int markOne = 40;
        int markTwo = 50;
        double expectedResult = 45.0;
        
        double actualResult = calculator.calculateAverage(markOne, markTwo);
        
        assertEquals(expectedResult, actualResult, 0.0);
    }
 
    
}
