package com.example.Ecommerce;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommerceApplication {

	public static void main(String[] args) {

		// Load dotenv FIRST before Spring starts
		Dotenv dotenv = Dotenv.configure()
				.directory("C:/Users/tiwar/Downloads/Ecommerce/Ecommerce")
				.ignoreIfMissing()
				.load();

		// Set ALL env variables as system properties
		dotenv.entries().forEach(entry ->
				System.setProperty(entry.getKey(), entry.getValue())
		);

		// Debug - check if PORT is loaded
		System.out.println("PORT = " + System.getProperty("PORT"));

		SpringApplication.run(EcommerceApplication.class, args);
	}

}
