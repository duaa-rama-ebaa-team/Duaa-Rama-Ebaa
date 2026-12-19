package com.fooddelivery.payment;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentServiceMockTest {
    @Test
    void mockedServiceReturnsPaidPayment() {
        PaymentService mockService = Mockito.mock(PaymentService.class);

        Payment fakePayment = new Payment(100);
        fakePayment.setStatus(PaymentStatus.PAID);
        Mockito.when(mockService.processPayment(100)).thenReturn(fakePayment);

        Payment result = mockService.processPayment(100);

        assertEquals(PaymentStatus.PAID, result.getStatus());
        Mockito.verify(mockService).processPayment(100);
    }

}