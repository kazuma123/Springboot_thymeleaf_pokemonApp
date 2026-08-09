package com.app_pokemon;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class AppPokemonApplication {

	public static void main(String[] args) {
		SpringApplication.run(AppPokemonApplication.class, args);
		system.out.println("Aplicación de Pokémon iniciada correctamente.");
	}

	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}
}
