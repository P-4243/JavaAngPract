package com.practice.JavaAng;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling//This bean scans your project for any method marked with @Scheduled and registers them in a background thread pool.
public class JavaAngApplication {

	public static void main(String[] args) {
		SpringApplication.run(JavaAngApplication.class, args);
	}
}
