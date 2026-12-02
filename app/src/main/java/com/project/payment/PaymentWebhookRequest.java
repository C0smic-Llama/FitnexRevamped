package com.project.payment;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record PaymentWebhookRequest(
        @NotNull
        UUID invoiceId,
        @NotBlank
        @Size(max = 100)
        String providerPaymentId){}
