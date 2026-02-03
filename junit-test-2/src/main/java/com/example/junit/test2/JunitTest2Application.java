package com.example.junit.test2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class JunitTest2Application {

	public static void main(String[] args) {
		ApplicationContext ac =SpringApplication.run(JunitTest2Application.class, args);
       Naminggame n = ac.getBean(Naminggame.class);
       try{
           n.naming("kavya");
       } catch (RuntimeException e) {
           System.out.println(e.getMessage());
       }
	}

}
