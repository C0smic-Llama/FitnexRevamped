package com.project.contracts;

import java.util.Objects;
import java.util.UUID;

public record PaymentSuccessful(UUID paymentID, UUID invoiceID, UUID memberID, UUID subscriptionID, long amount) {
    public PaymentSuccessful {
        Objects.requireNonNull(paymentID,"paymentId");
        Objects.requireNonNull(invoiceID,"invoiceId");
        Objects.requireNonNull(memberID,"memberId");
        Objects.requireNonNull(subscriptionID,"subscriptionId");

    }

}
