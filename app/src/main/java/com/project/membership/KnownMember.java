package com.project.membership;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;


@Entity
@Table(name = "known_members", schema = "membership_db")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class KnownMember {

    @Id
    private UUID memberId;

    @Column(nullable = false)
    private String name;
    @Column(nullable = false)
    private String email;

    @Column(nullable = false)
    private Instant registeredAt;

    @Column(nullable = false)
    private Instant receivedAt;
}
