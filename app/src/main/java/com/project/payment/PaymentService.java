package com.project.payment;


import com.project.contracts.PaymentSuccessful;
import com.project.platform.EventPublisher;
import com.project.platform.InvoiceAlreadyPaidException;
import com.project.platform.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    public record Result(Payment payment, boolean duplicate) {
    }

    private final InvoiceRepository invoices;
    private final PaymentRepository payments;
    private final EventPublisher events;

    @Transactional(readOnly = true)
    public Result recordPayment(UUID invoiceId, String providerPaymentId) {
        Optional<Payment> existing = payments.findByProviderPaymentId(providerPaymentId);
        if (existing.isPresent()) {
            log.info("Duplicate webhook for providerPaymentId : {}", providerPaymentId);
            return new Result(existing.get(), true);
        }

        Invoice invoice = invoices.findById(invoiceId).orElseThrow(() -> new ResourceNotFoundException("Invoice not found with id : " + invoiceId));
        if (invoice.getStatus() == Invoice.InvoiceStatus.PAID)
            throw new InvoiceAlreadyPaidException(invoiceId);

        Payment payment = payments.saveAndFlush(new Payment(invoice.getId(), providerPaymentId, invoice.getAmount()));

        invoice.markPaid();

        events.publish(new PaymentSuccessful(
                payment.getId(),
                invoice.getId(),
                invoice.getMemberId(),
                invoice.getSubscriptionId(),
                invoice.getAmount()));

        return new Result(payment, false);

    }
}
