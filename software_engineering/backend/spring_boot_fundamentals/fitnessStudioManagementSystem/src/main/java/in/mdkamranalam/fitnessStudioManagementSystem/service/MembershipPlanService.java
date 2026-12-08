package in.mdkamranalam.fitnessStudioManagementSystem.service;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;

import in.mdkamranalam.fitnessStudioManagementSystem.entity.Member;
import in.mdkamranalam.fitnessStudioManagementSystem.repository.MemberRepository;
import jakarta.transaction.Transactional;

@Service
@RequiredArgsConstructor
public class MembershipPlanService {
    private final MemberRepository memberRepository;

    @Transactional
    public Member removeMembershipPlanOfAMember(Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow();

        member.setMembershipPlan(null);

        return member;
    }

}
