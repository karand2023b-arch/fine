package com.demo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class EmployeeAppTest {

    @Test
    void testGoodSalary() {
        assertEquals("Good", EmployeeApp.checkSalary(50000));
    }

    @Test
    void testLowSalary() {
        assertEquals("Low", EmployeeApp.checkSalary(20000));
    }

    @Test
    void testInvalidSalary() {
        assertEquals("Invalid", EmployeeApp.checkSalary(-100));
    }
}