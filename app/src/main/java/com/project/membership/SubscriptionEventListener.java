package com.project.membership;

import com.project.contracts.InvoiceCreated;
import com.project.contracts.MembershipActivated;
import com.project.contracts.PaymentSuccessfull;
import com.project.platform.EventHandlerSupport;
import com.project.platform.EventPublisher;
import com.project.platform.LocalEvent;
import com.project.platform.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.util.UUID;


@Component
    @RequiredArgsConstructor
    class SubscriptionEventListener {

        private final SubscriptionRepository subscriptions;
        private final EventPublisher events;

        @Async
        @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
        @Transactional(propagation = Propagation.REQUIRES_NEW)
        public void onInvoiceCreated(LocalEvent<InvoiceCreated> event) {
            EventHandlerSupport.handle(event.envelope(), e -> {
                Subscription s = load(e.subscriptionId());
                s.awaitPayment(e.invoiceId(), e.paymentURL());
            });
        }

        @Async
        @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
        @Transactional(propagation = Propagation.REQUIRES_NEW)
        public void onPaymentSucceeded(LocalEvent<PaymentSuccessfull> event) {
            EventHandlerSupport.handle(event.envelope(), e -> {
                Subscription s = load(e.subscriptionID());
                if (s.activate()) {
                    events.publish(new MembershipActivated(s.getId(), s.getMemberId()));
                }
            });
        }

        private Subscription load(UUID subscriptionId) {
            return subscriptions.findById(subscriptionId)
                    .orElseThrow(() -> new ResourceNotFoundException("Subscription " + subscriptionId + " not found"));
        }
}
