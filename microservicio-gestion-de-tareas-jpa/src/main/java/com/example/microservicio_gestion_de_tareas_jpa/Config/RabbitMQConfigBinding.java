package com.example.microservicio_gestion_de_tareas_jpa.Config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.amqp.core.Queue;

@Configuration
public class RabbitMQConfigBinding{

    private final Queue queue;
    private final DirectExchange exchange;

    public RabbitMQConfigBinding(Queue queue, DirectExchange exchange){
        this.queue = queue;
        this.exchange = exchange;
    }
    
    @Bean
    public Binding binding(){
        return BindingBuilder.bind(queue).to(exchange).with("jobs.execute");
    }
}
