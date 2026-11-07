package delivery.notification;

import java.util.Properties;
import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;

/**
 * Sends real email through Gmail SMTP using an App Password.
 * Credentials must be supplied through environment variables, never source code.
 */
public class SmtpEmailNotificationChannel implements NotificationChannel {
    private final String username;
    private final String password;

    public SmtpEmailNotificationChannel(String username, String password) {
        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("SMTP username and password are required.");
        }
        this.username = username;
        this.password = password;
    }

    @Override
    public void sendNotification(String recipient, String subject, String message) {
        if (recipient == null || recipient.trim().isEmpty()
                || subject == null || message == null) {
            throw new IllegalArgumentException("Recipient, subject, and message are required.");
        }

        Properties properties = new Properties();
        properties.put("mail.smtp.auth", "true");
        properties.put("mail.smtp.starttls.enable", "true");
        properties.put("mail.smtp.host", "smtp.gmail.com");
        properties.put("mail.smtp.port", "587");
        properties.put("mail.smtp.connectiontimeout", "10000");
        properties.put("mail.smtp.timeout", "10000");
        properties.put("mail.smtp.writetimeout", "10000");

        Session session = Session.getInstance(properties, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(username, password);
            }
        });

        try {
            Message email = new MimeMessage(session);
            email.setFrom(new InternetAddress(username));
            email.setRecipients(Message.RecipientType.TO,
                    InternetAddress.parse(recipient, true));
            email.setSubject(subject);
            email.setText(message);
            Transport.send(email);
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to send email notification.", exception);
        }
    }
}
