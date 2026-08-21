package com.example.app.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    @Autowired(required = false)
    private JavaMailSender mailSender;

    @Value("${spring.mail.username:noreply@example.com}")
    private String fromEmail;

    @Value("${app.frontend.url:http://127.0.0.1:5500}")
    private String frontendUrl;

    public void sendPasswordResetEmail(String toEmail, String token) {
        String resetLink = frontendUrl + "/reset-password.html?token=" + token;
        
        // Log prominently for development / testing without live SMTP
        logger.info("==================================================================");
        logger.info("PASSWORD RESET EMAIL TRIGGERED");
        logger.info("To: {}", toEmail);
        logger.info("Reset Token: {}", token);
        logger.info("Reset Link: {}", resetLink);
        logger.info("==================================================================");

        if (mailSender != null) {
            try {
                SimpleMailMessage message = new SimpleMailMessage();
                message.setFrom(fromEmail);
                message.setTo(toEmail);
                message.setSubject("Password Reset Request");
                message.setText("Hello,\n\n"
                        + "You requested to reset your password. Click the link below to set a new password:\n"
                        + resetLink + "\n\n"
                        + "This link will expire in 15 minutes.\n"
                        + "If you did not request this, please ignore this email.\n\n"
                        + "Regards,\nSecurity Team");

                mailSender.send(message);
                logger.info("Password reset email successfully sent via SMTP to {}", toEmail);
            } catch (Exception e) {
                logger.warn("Could not dispatch SMTP email (SMTP host may not be running locally): {}. Development reset link is logged above.", e.getMessage());
            }
        }
    }
}
