
package com.fooddelivery.payment;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CashPaymentServiceTest {

    @Test
    void validAmountIsPaid() {
        CashPaymentService service = new CashPaymentService();
        Payment payment = service.processPayment(50);

        assertEquals(PaymentStatus.PAID, payment.getStatus());
    }
    @Test
    void nanAmountFails() {
        CashPaymentService service = new CashPaymentService();
        Payment payment = service.processPayment(Double.NaN);

        assertEquals(PaymentStatus.FAILED, payment.getStatus());
    }

    @Test
    void zeroAmountFails() {
        CashPaymentService service = new CashPaymentService();
        Payment payment = service.processPayment(0);

        assertEquals(PaymentStatus.FAILED, payment.getStatus());
    }

    @Test
    void negativeAmountFails() {
        CashPaymentService service = new CashPaymentService();
        Payment payment = service.processPayment(-5);

        assertEquals(PaymentStatus.FAILED, payment.getStatus());
    }

    @Test
    void infiniteAmountFails() {
        CashPaymentService service = new CashPaymentService();
        Payment payment = service.processPayment(Double.POSITIVE_INFINITY);

        assertEquals(PaymentStatus.FAILED, payment.getStatus());
    }
}
