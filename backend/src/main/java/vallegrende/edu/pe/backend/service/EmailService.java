package vallegrende.edu.pe.backend.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendEmailAsync(String to, String subject, String body) {
        CompletableFuture.runAsync(() -> {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setTo(to);
                message.setSubject(subject);
                message.setText(body);
                message.setFrom("wawalu.soporte@gmail.com");
                
                mailSender.send(message);
                System.out.println("Email successfully sent to: " + to);
            } catch (Exception e) {
                System.err.println("Error sending email to " + to + ": " + e.getMessage());
            }
        });
    }
}
