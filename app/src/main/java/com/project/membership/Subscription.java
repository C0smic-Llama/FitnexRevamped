package com.project.membership;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "subscriptions", schema = "membership_db")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Subscription {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID memberId;

    @Column(nullable = false)
    private UUID planId;

    @Enumerated(EnumType.STRING)
    private SubscriptionStatus status;

    @Column(nullable = false)
    private long amount;

    private UUID invoiceId;
    private String paymentUrl;

    @Column(nullable = false)
    private Instant createdAt;

    @Column(nullable = false)
    private Instant updatedAt;

    private Instant activatedAt;

    @Version
    private long version;

    public Subscription(UUID memberId, Plan plan) {
        this.id = UUID.randomUUID();
        this.memberId = memberId;
        this.planId = plan.getId();
        this.amount = plan.getPrice();
        this.status = SubscriptionStatus.PENDING;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;
    }

    public void awaitPayment(UUID invoiceId, String paymentUrl) {
        if (this.invoiceId == null) {
            this.invoiceId = invoiceId;
            this.paymentUrl = paymentUrl;
        }
        if (status == SubscriptionStatus.PENDING) {
            status = SubscriptionStatus.AWAITING_PAYMENT;
        }
        updatedAt = Instant.now();
    }

    public boolean activate() {
        if (status == SubscriptionStatus.ACTIVE) {
            return false;
        }
        status = SubscriptionStatus.ACTIVE;
        activatedAt = Instant.now();
        updatedAt = activatedAt;
        return true;
    }

    public enum SubscriptionStatus {
        PENDING,
        AWAITING_PAYMENT,
        ACTIVE
    }
}


