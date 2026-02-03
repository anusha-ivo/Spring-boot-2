package com.example.junit.test;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DivideTest {
    @Test
    public void show() {
        Divide d2 = new Divide();
        assertThrows(IllegalArgumentException.class,()->d2.devide(10,0));


    }
}