package com.example.BookNest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class BookNestApplication {

	public static void main(String[] args) {
		SpringApplication.run(BookNestApplication.class, args);
	}
}