
package edu.university.notification;


public interface NotificationChannel {
    void sendNotification(String recipient, String subject, String message);
}
