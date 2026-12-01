package com.project.membership;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface KnownMemberRepository extends JpaRepository<KnownMember, UUID> {
}
