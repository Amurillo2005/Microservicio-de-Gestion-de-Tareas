package com.example.microservicio_gestion_de_tareas_jpa;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MicroservicioGestionDeTareasJpaApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicioGestionDeTareasJpaApplication.class, args);
	}

}
