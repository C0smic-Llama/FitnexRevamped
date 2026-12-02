package com.project.payment;

import java.time.Instant;
import java.util.UUID;

public record InvoiceResponse(UUID id, UUID subscriptionId, UUID memberId, long amount,
                              Invoice.InvoiceStatus status, String paymentUrl, Instant createdAt,
                              Instant paidAt) {

    static InvoiceResponse from(Invoice i){
        return new InvoiceResponse(i.getId(),i.getSubscriptionId(),i.getMemberId(),i.getAmount(),i.getStatus()
        ,i.getPaymentUrl(),i.getCreatedAt(),i.getPaidAt());
    }
}
