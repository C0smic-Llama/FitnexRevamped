package com.project.payment;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "payments", schema = "payment_db")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Payment {
    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID invoiceId;

    @Column(nullable = false)
    private String providerPaymentId;

    @Column(nullable = false)
    private long amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PaymentStatus status;

    @Column(nullable = false)
    private Instant paidAt;


    public Payment(UUID invoiceId, String providerPaymentId, long amount){
        this.id = UUID.randomUUID();
        this.invoiceId = invoiceId;
        this.providerPaymentId = providerPaymentId;
        this.amount = amount;
        this.status = PaymentStatus.SUCCEEDED;
        this.paidAt = Instant.now();
    }

    public enum PaymentStatus {
        SUCCEEDED
    }
}
