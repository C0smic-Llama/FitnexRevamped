package com.project.payment;


import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "invoices", schema = "payment_db")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Invoice {

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID subscriptionId;

    @Column(nullable = false)
    private UUID memberId;

    @Column(nullable = false)
    private long amount;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private InvoiceStatus status;

    @Column(nullable = false)
    private String paymentUrl;

    @Column(nullable = false)
    private Instant createdAt;

    private Instant paidAt;

    @Version
    private Long version;

    public Invoice(UUID subscriptionId, UUID memberId,long amount, String paymentBaseUrl){
        this.id = UUID.randomUUID();
        this.subscriptionId = subscriptionId;
        this.memberId = memberId;
        this.amount = amount;
        this.status = InvoiceStatus.OPEN;
        this.paymentUrl = paymentBaseUrl + "/pay/" + id;
        this.createdAt = Instant.now();
    }
     public boolean markPaid(){
        if (status == InvoiceStatus.PAID)
            return false;
        status = InvoiceStatus.PAID;
        paidAt = Instant.now();
        return true;
     }


    public enum InvoiceStatus{
        OPEN,
        PAID
    }
}
