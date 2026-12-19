package edu.university.payment;

import edu.university.exception.BelowMinimumOrderException;
import edu.university.exception.InvalidAddressException;
import edu.university.exception.InvalidStatusTransitionException;
import edu.university.exception.OrderNotCancellableException;
import edu.university.exception.OutsideDeliveryZoneException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PaymentModelTest {

    @Test
    void newPaymentIsPending() {
        Payment payment = new Payment(25);
        assertEquals(25, payment.getAmount(), 0.001);
        assertEquals(PaymentStatus.PENDING, payment.getStatus());

        payment.setStatus(PaymentStatus.PAID);
        assertEquals(PaymentStatus.PAID, payment.getStatus());
        assertEquals(3, PaymentStatus.values().length);
    }

    @Test
    void exceptionsKeepTheirMessage() {
        assertEquals("a", new BelowMinimumOrderException("a").getMessage());
        assertEquals("b", new InvalidAddressException("b").getMessage());
        assertEquals("c", new InvalidStatusTransitionException("c").getMessage());
        assertEquals("d", new OrderNotCancellableException("d").getMessage());
        assertEquals("e", new OutsideDeliveryZoneException("e").getMessage());
    }
}
