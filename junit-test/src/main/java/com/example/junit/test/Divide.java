package com.example.junit.test;

import org.springframework.stereotype.Component;

@Component
public class Divide {
    public int  devide(int a,int b){
        if(b==0){
            throw new IllegalArgumentException("cannot divided by 0");

        }
        return a/b;

    }
}
