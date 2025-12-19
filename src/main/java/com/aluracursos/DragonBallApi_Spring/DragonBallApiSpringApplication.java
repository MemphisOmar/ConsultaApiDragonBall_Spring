package com.aluracursos.DragonBallApi_Spring;

import com.aluracursos.DragonBallApi_Spring.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DragonBallApiSpringApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DragonBallApiSpringApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal();
		principal.muestraMenu();
	}
}
