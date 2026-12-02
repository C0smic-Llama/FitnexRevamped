CREATE UNIQUE INDEX uq_invoices_subscription
    ON payment_db.invoices (subscription_id);