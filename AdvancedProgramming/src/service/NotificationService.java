package service;

import model.Customer;

public class NotificationService {
    public void sendRepairReadyNotification(Customer customer, String jobId) {
        System.out.println("📢 Notification sent to " + customer.getEmail() +
                ": Your equipment repair (Job ID: " + jobId + ") is ready for collection.");
    }

    public void sendPromotionalOffer(Customer customer, String offerText) {
        System.out.println("💌 Promo to " + customer.getEmail() + ": " + offerText);
    }
}