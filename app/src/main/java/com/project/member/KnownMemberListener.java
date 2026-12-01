package com.project.member;


import com.project.contracts.MemberRegistered;
import com.project.platform.EventHandlerSupport;
import com.project.platform.LocalEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

import java.time.Instant;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;

@Component
@RequiredArgsConstructor
public class KnownMemberListener {

    private final JdbcTemplate jdbc;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void on(LocalEvent<MemberRegistered> event) {
        EventHandlerSupport.handle(event.envelope(), m ->
                jdbc.update("""
                        INSERT INTO membership_db.known_members(member_id,name,email, registered_at, received_at)
                        VALUES(?,?,?,?, now())
                        ON CONFLICT (member_id) DO NOTHING""", m.memberId(), m.name(), m.email(), OffsetDateTime.ofInstant(event.envelope().occurredAt(), ZoneOffset.UTC)));
    }


}
