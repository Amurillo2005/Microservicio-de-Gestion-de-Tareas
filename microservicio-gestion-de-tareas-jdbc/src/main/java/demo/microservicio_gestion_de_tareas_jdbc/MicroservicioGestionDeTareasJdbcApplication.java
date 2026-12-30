package demo.microservicio_gestion_de_tareas_jdbc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class MicroservicioGestionDeTareasJdbcApplication {

	public static void main(String[] args) {
		SpringApplication.run(MicroservicioGestionDeTareasJdbcApplication.class, args);
	}

}
