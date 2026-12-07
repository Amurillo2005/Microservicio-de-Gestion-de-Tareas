package com.example.microservicio_gestion_de_tareas_jpa.Producer;

import java.util.UUID;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class Producer {
    
    private final RabbitTemplate template;
    
    public Producer(RabbitTemplate template){
        this.template = template;
    }

    public void sendMessage(UUID id) {
        template.convertAndSend("jobs.exchange", "jobs.execute", id.toString());
    }
}
