package com.project.payment;


import com.project.contracts.InvoiceCreated;
import com.project.contracts.MembershipPending;
import com.project.platform.EventHandlerSupport;
import com.project.platform.EventPublisher;
import com.project.platform.LocalEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
public class MembershipPendingListener {

    private final InvoiceRepository invoices;
    private final EventPublisher events;
    private final String baseUrl;

    MembershipPendingListener(InvoiceRepository invoices, EventPublisher events,
                              @Value("${payment.base-url}")
                              String baseUrl) {

        this.invoices = invoices;
        this.events = events;
        this.baseUrl = baseUrl;

    }

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void onMembershipPending(LocalEvent<MembershipPending> event) {
        EventHandlerSupport.handle(event.envelope(), e -> {
            if (invoices.findBySubscriptionId(e.subscriptionID()).isPresent()) {
                log.info("Invoice already exists for subscription {}", e.subscriptionID());
                return;
            }
            Invoice invoice = invoices.saveAndFlush(new Invoice(e.subscriptionID(), e.memberID(), e.amount(), baseUrl));

            events.publish(new InvoiceCreated(invoice.getId(), invoice.getSubscriptionId(), invoice.getPaymentUrl()));
        });
    }

}
