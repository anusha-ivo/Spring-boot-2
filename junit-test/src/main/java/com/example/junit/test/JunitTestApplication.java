package com.example.junit.test;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JunitTestApplication {

	public static void main(String[] args)
    {
	ApplicationContext ac =SpringApplication.run(JunitTestApplication.class, args);
    Divide d =ac.getBean(Divide.class);
    try {
        d.devide(10, 0);
    } catch (Exception e) {
       System.out.println( e.getMessage());
    }
	}

}
