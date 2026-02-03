package com.example.junit.test2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NaminggameTest {
    @Test
    public void display(){
        Naminggame n2=new Naminggame();
        assertThrows(IllegalArgumentException.class,()->n2.naming("kavya"));
    }

}
