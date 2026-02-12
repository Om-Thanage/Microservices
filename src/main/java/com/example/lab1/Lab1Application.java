package com.example.lab1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Lab1Application implements org.springframework.boot.CommandLineRunner {

    @org.springframework.beans.factory.annotation.Autowired
    private Employee employee;

	public static void main(String[] args) {
		SpringApplication.run(Lab1Application.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Initial Employee State: " + employee);
    }
}
