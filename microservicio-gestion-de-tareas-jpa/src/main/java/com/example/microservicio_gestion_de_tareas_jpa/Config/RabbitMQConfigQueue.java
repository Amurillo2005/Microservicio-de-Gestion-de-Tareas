package com.example.microservicio_gestion_de_tareas_jpa.Config;

import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.QueueBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.amqp.core.Queue;

@Configuration 
public class RabbitMQConfigQueue {
    
    @Bean
    public Queue jobsQueue() {
        return QueueBuilder.durable("jobs.queue").build();
    }

}
