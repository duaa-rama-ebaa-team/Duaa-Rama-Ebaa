package edu.university.notification;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SmtpEmailNotificationChannelTest {

    @Test
    void constructorRejectsMissingCredentials() {
        assertThrows(IllegalArgumentException.class, () -> new SmtpEmailNotificationChannel(null, "pw"));
        assertThrows(IllegalArgumentException.class, () -> new SmtpEmailNotificationChannel(" ", "pw"));
        assertThrows(IllegalArgumentException.class, () -> new SmtpEmailNotificationChannel("user@example.com", null));
        assertThrows(IllegalArgumentException.class, () -> new SmtpEmailNotificationChannel("user@example.com", " "));
    }

    @Test
    void sendRejectsMissingFields() {
        SmtpEmailNotificationChannel channel = new SmtpEmailNotificationChannel("user@example.com", "pw");
        assertThrows(IllegalArgumentException.class, () -> channel.sendNotification(null, "s", "m"));
        assertThrows(IllegalArgumentException.class, () -> channel.sendNotification(" ", "s", "m"));
        assertThrows(IllegalArgumentException.class, () -> channel.sendNotification("a@b.com", null, "m"));
        assertThrows(IllegalArgumentException.class, () -> channel.sendNotification("a@b.com", "s", null));
    }

    @Test
    void sendWrapsMailFailuresInIllegalStateException() {
        // the sender address has no domain, so building the message fails before any network call
        SmtpEmailNotificationChannel channel = new SmtpEmailNotificationChannel("no-domain-sender", "pw");
        assertThrows(IllegalStateException.class, () -> channel.sendNotification("a@b.com", "s", "m"));
    }
}
