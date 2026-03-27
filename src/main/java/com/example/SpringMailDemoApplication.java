package com.example;

import org.springframework.mail.javamail.JavaMailSenderImpl;

// import javax.mail.Session;
import java.util.Properties;

public class SpringMailDemoApplication {

    public static void main(String[] args) {
        JavaMailSenderImpl mailSender = new JavaMailSenderImpl();
        // Session session = getSession();
        // mailSender.setSession(session);
        // System.out.println("Session has been set successfully.");
    }

    // public static Session getSession() {
    //     Properties properties = new Properties();
    //     properties.put("mail.smtp.auth", "true");
    //     properties.put("mail.smtp.starttls.enable", "true");
    //     properties.put("mail.smtp.host", "smtp.example.com");
    //     properties.put("mail.smtp.port", "587");
        
    //     return Session.getInstance(properties);
    // }
}
