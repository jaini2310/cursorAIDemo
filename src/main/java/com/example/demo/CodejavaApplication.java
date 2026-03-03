package com.example.demo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("com.example.demo")
public class CodejavaApplication {
	public static void main(String[] args) {
		SpringApplication.run(CodejavaApplication.class, args);
	}
}
