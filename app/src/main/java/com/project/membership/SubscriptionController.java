package com.project.membership;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/subscriptions")
@RequiredArgsConstructor
public class SubscriptionController {

    private final SubscriptionService service;

    @PostMapping
    ResponseEntity<SubscriptionResponse> subscribe(@Valid
                                                   @RequestBody
                                                   SubscriptionRequest req) {
        Subscription s = service.subscribe(req.memberId(), req.planID());
        return ResponseEntity.accepted().body(SubscriptionResponse.from(s));
    }

    @GetMapping("/{id}")
    SubscriptionResponse get(@PathVariable("id")
                             UUID id) {
        return SubscriptionResponse.from(service.get(id));
    }
}
