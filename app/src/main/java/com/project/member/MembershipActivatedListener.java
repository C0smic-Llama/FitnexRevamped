package com.project.member;


import com.project.contracts.MembershipActivated;
import com.project.platform.EventHandlerSupport;
import com.project.platform.LocalEvent;
import com.project.platform.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.event.TransactionPhase;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@Slf4j
@RequiredArgsConstructor
public class MembershipActivatedListener {

    private final MemberRepository members;

    @Async
    @TransactionalEventListener(phase = TransactionPhase.AFTER_COMMIT)
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void onMembershipActivated(LocalEvent<MembershipActivated> event){
        EventHandlerSupport.handle(event.envelope(),e->{
            Member member = members.findById(e.memberId()).orElseThrow(()->new ResourceNotFoundException("Member not found with ID : "+e.memberId()));

            if(!member.activate()){
                log.info("Member {} is already active",e.memberId());

            }
        });
    }
}
