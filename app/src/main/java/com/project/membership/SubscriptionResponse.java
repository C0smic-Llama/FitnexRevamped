package com.project.membership;

import java.time.Instant;
import java.util.UUID;

public record SubscriptionResponse(UUID id, UUID memberID, UUID planId, Subscription.SubscriptionStatus status,
                                   long amount, String paymentUrl, Instant createdAt, Instant updatedAt) {

    static SubscriptionResponse from(Subscription s){
        return new SubscriptionResponse(s.getId(), s.getMemberId(), s.getPlanId(),
                s.getStatus(), s.getAmount(), s.getPaymentUrl(),
                s.getCreatedAt(), s.getActivatedAt());
    }
}
