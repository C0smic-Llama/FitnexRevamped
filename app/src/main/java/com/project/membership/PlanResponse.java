package com.project.membership;

import java.util.UUID;

public record PlanResponse(UUID id ,String name,String code, int duration, long price) {

    static PlanResponse from(Plan p){
        return new PlanResponse(p.getId(),p.getName(),p.getCode(),p.getDuration(),p.getPrice());

    }
}
