package demo.microservicio_gestion_de_tareas_jdbc.Config;

import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.ExchangeBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfigExchange {
    
    @Bean
    public DirectExchange jobsExchange(){
        return ExchangeBuilder.directExchange("jobs.exchange").durable(true).build();
    }
}
