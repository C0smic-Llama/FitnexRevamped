package com.project.membership;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record SubscriptionRequest(@NotNull
                                  UUID memberId,
                                  @NotNull
                                  UUID planID) {
}
