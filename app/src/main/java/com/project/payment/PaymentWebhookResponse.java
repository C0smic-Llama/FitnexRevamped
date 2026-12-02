package com.project.payment;

import java.util.UUID;

public record PaymentWebhookResponse(UUID paymentId, boolean duplicate) {
}
