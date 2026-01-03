package com.example.Cakebaker;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CakebakerApplication implements CommandLineRunner {

	CakeBackery cakeBackeryobj;

	public CakebakerApplication(CakeBackery cakeBackeryobj){
		this.cakeBackeryobj = cakeBackeryobj;
	}

	public static void main(String[] args) {
		SpringApplication.run(CakebakerApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		cakeBackeryobj.cakeBake();
	}
}
