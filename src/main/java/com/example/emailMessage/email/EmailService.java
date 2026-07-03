package com.example.emailMessage.email;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.thymeleaf.spring6.SpringTemplateEngine;
import org.thymeleaf.context.Context;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;
    private final SpringTemplateEngine templateEngine;


    public void sendWelcomeEmail(String email) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(email);

        message.setSubject("Welcome");

        message.setText("Welcome to Student System ❤️");

        mailSender.send(message);

    }

    public void sendHtmlEmail(String email) throws MessagingException {

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message);

        helper.setTo(email);
        helper.setSubject("Welcome");
        helper.setText("""
<h1>Welcome ❤️</h1>

<p>Thanks for joining us.</p>

""", true);
        mailSender.send(message);

    }

    public void sendHtmlEmailTemplate(String email) throws MessagingException {
        Context context = new Context();
        context.setVariable("name","Mostafa Maher");
        context.setVariable("email","mosta@gmail.com");
        String html =
                templateEngine.process("welcome", context);


        MimeMessage message =
                mailSender.createMimeMessage();
        MimeMessageHelper helper =
                new MimeMessageHelper(message);
        helper.setTo(email);
        helper.setSubject("Welcome");
        helper.setText(html,true);
        mailSender.send(message);
    }








    @Async("mailTaskExecutor")
    public void send(String to, EmailTemplate template, Object... args) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject(template.getSubject());
        message.setText(template.buildBody(args));
        mailSender.send(message);
    }
}
