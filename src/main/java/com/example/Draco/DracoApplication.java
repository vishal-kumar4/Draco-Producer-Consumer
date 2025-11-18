package com.example.Draco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class DracoApplication {
	public static void main(String[] args) {
		SpringApplication.run(DracoApplication.class, args);
	}
}
