package service;

import java.util.Properties;
import javax.mail.*;
import javax.mail.internet.*;

public class SendOTPService {
    public static void sendOTP(String email, String otp) {
        final String from = "filehideprojectid15@gmail.com";
        final String password = "wwgh croe whcc ykwo";
        try {
            Properties props = new Properties();
            props.put("mail.smtp.auth", true);
            props.put("mail.smtp.starttls.enable", true);
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");

            Session session = Session.getInstance(props, new javax.mail.Authenticator() {
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(from, password);
                }
            });

            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress(from));
            message.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(email)
            );
            message.setSubject("Your OTP Code");
            message.setText("Your OTP is: " + otp);

            Transport.send(message);
            System.out.println("OTP Sent Successfully to: " + email);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }
}