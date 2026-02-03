package com.example.junit.test2;

import org.springframework.stereotype.Component;

@Component
public class Naminggame {
    public String naming(String name){
        if(name.equals("kavya")){
            throw new IllegalArgumentException("name must anu");
        }
        else {
            return name;
        }
    }
}
