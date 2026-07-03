package com.example.emailMessage;

import com.example.emailMessage.email.EmailService;
import com.example.emailMessage.email.EmailTemplate;
import jakarta.mail.MessagingException;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class EmailMessageApplication implements CommandLineRunner {

    private final EmailService emailService;

    public static void main(String[] args) {
        SpringApplication.run(EmailMessageApplication.class, args);
    }

    @Override
    public void run(String... args) throws MessagingException {
        emailService.send("mstfyabwsdyt@gmail.com", EmailTemplate.WELCOME,"Mostafa");
    }
}
