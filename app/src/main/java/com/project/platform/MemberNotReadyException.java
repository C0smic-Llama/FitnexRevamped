package com.project.platform;

import java.util.UUID;

public class MemberNotReadyException extends RuntimeException {
    public MemberNotReadyException(UUID id) {
        super("Member with id "+id+" not yet ready for the subscription service");
    }
}
