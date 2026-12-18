package com.example.microservicio_gestion_de_tareas_jpa.Service.EmailService;

import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.SimpleMailMessage;

@Service
public class EmailService {
    
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender){
        this.mailSender = mailSender;
    }

    public void sendEmail(String to, String subject, String text){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(subject);
        message.setText(text);
        message.setFrom("murilloandrescaleb@gmail.com");

        mailSender.send(message);
    }

    @Bean
    CommandLineRunner testEmail(EmailService emailService) {
        return args -> {
            emailService.sendEmail(
                "cervantescamachoibeth@gmail.com",
                "Prueba de envío",
                "Este es un correo de prueba desde Spring Boot."
            );
        };
    }
}
