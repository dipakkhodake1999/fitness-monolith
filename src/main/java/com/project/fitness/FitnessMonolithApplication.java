package com.project.fitness;

import org.springframework.boot.SpringApplication;

import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan("com")
public class FitnessMonolithApplication {

	public static void main(String[] args) {
		SpringApplication.run(FitnessMonolithApplication.class, args);

	}

}
