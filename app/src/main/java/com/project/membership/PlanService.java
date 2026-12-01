package com.project.membership;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlanService {

    private final PlanRepository plans;

    @Transactional(readOnly = true)
    public List<Plan> activePlans(){
        return plans.findByActiveTrueOrderByPrice();
    }
}
