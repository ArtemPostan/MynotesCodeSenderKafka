package postanogov.dev.kafkapostmicro.service;

import postanogov.dev.kafkapostmicro.dto.MailEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailConsumer {

    private final JavaMailSender mailSender;

    public EmailConsumer(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @KafkaListener(topics = "mail-notifications", groupId = "mail-group")
    public void listen(MailEvent event) {
        System.out.println("Получено сообщение из Kafka для: " + event.getEmail());

        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("mynotesservice@inbox.ru");
        message.setTo(event.getEmail());
        message.setSubject("Код подтверждения MyNotes");
        message.setText("Ваш код для привязки почты: " + event.getCode());

        mailSender.send(message);
        System.out.println("Письмо успешно отправлено!");
    }
}