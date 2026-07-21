package com.ms.email_microsservice.service;

import com.ms.email_microsservice.entity.EmailEntity;
import com.ms.email_microsservice.enums.StatusEmail;
import com.ms.email_microsservice.repository.EmailRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final EmailRepository repository;
    private final JavaMailSender emailSender;

    @Value(value = "${spring.mail.username}")
    private String emailFrom;

    public EmailEntity sendEmail(EmailEntity emailEntity) {
        try{
            emailEntity.setSendDateEmail(LocalDateTime.now());
            emailEntity.setEmailFrom(emailFrom);

            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(emailEntity.getEmailTo());
            message.setSubject(emailEntity.getSubject());
            message.setText(emailEntity.getText());

            emailSender.send(message);

            emailEntity.setStatusEmail(StatusEmail.SENT);
        } catch (MailException ex) {
            emailEntity.setStatusEmail(StatusEmail.ERROR);
        } finally {
            return repository.save(emailEntity);
        }
    }
}
