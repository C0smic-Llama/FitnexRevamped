package com.project.membership;


import com.project.contracts.MembershipPending;
import com.project.platform.EventPublisher;
import com.project.platform.MemberNotReadyException;
import com.project.platform.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubscriptionService {


    private final KnownMemberRepository knownMembers;
    private final PlanRepository plans;
    private final SubscriptionRepository subscriptions;
    private final EventPublisher events;

    @Transactional
    public Subscription subscribe(UUID memberId, UUID planId) {
        KnownMember member = knownMembers.findById(memberId)
                .orElseThrow(() -> new MemberNotReadyException(memberId));
        Plan plan = plans.findByIdAndActiveTrue(planId)
                .orElseThrow(() -> new ResourceNotFoundException("Plan " + planId + " not found"));

        Subscription subscription = subscriptions.saveAndFlush(new Subscription(memberId, plan));

        events.publish(new MembershipPending(
                subscription.getId(),
                memberId,
                plan.getPrice(),
                member.getEmail(),
                plan.getId()));

        return subscription;
    }

    @Transactional(readOnly = true)
    public Subscription get(UUID id) {
        return subscriptions.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Subscription " + id + " not found"));
    }
}

