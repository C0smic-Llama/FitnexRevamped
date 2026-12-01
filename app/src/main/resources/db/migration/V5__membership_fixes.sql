ALTER TABLE membership_db.subscriptions
    ALTER COLUMN activated_at DROP NOT NULL;

ALTER TABLE membership_db.known_members
ALTER COLUMN name TYPE varchar(100),
    ALTER COLUMN email TYPE varchar(254);

CREATE UNIQUE INDEX uq_subscriptions_open_per_member
    ON membership_db.subscriptions (member_id)
    WHERE status IN ('PENDING', 'AWAITING_PAYMENT', 'ACTIVE');

-- Safe if the plans were already seeded: existing codes are skipped.
INSERT INTO membership_db.plans (id, name, code, duration, price, active)
VALUES (gen_random_uuid(), 'Monthly',   'MONTHLY',     30,  150000, true),
       (gen_random_uuid(), 'Quarterly', 'QUARTERLY',   90,  400000, true),
       (gen_random_uuid(), 'Annual',    'ANNUAL',     365, 1400000, true)
    ON CONFLICT (code) DO NOTHING;