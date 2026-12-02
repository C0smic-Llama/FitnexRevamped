package com.project.payment;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentWebhookController {

    private final PaymentService service;

    @PostMapping
    PaymentWebhookResponse webhook(@Valid
                                   @RequestBody
                                   PaymentWebhookRequest req){

        PaymentService.Result result = service.recordPayment(req.invoiceId(),req.providerPaymentId());
        return new PaymentWebhookResponse(result.payment().getId(), result.duplicate());

    }
}
