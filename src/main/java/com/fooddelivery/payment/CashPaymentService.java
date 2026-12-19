
package com.fooddelivery.payment;

public class CashPaymentService implements PaymentService {

    @Override
    public Payment processPayment(double amount) {

        Payment payment = new Payment(amount);

        if (amount > 0 && Double.isFinite(amount)) {
            payment.setStatus(PaymentStatus.PAID);
        } else {
            payment.setStatus(PaymentStatus.FAILED);
        }

        return payment;
    }
}
