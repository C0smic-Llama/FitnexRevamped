package com.project.platform;

import java.util.UUID;

public class InvoiceAlreadyPaidException extends RuntimeException {
    public InvoiceAlreadyPaidException(UUID id) {
        super("Invoice : "+id+" already paid");
    }
}
