package com.export.agroexport.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.web.bind.annotation.*;

import com.export.agroexport.model.ContactRequest;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:4200")
public class ContactController {

    @Autowired
    private JavaMailSender mailSender;

    @PostMapping
    public String sendEmail(@RequestBody ContactRequest request) {

        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo("leosouvick1@gmail.com");
        message.setSubject("New Contact Form Submission from " + request.getName());
        message.setText(
                "Name: " + request.getName() + "\n" +
                "Email: " + request.getEmail() + "\n\n" +
                "Message:\n" + request.getMessage()
        );

        mailSender.send(message);

        return "Email sent successfully!";
    }
}
