package in.mdkamranalam.fitnessStudioManagementSystem.service;

import org.springframework.stereotype.Service;

import in.mdkamranalam.fitnessStudioManagementSystem.entity.Member;
import in.mdkamranalam.fitnessStudioManagementSystem.entity.MembershipPlan;
import in.mdkamranalam.fitnessStudioManagementSystem.repository.MemberRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {
    
    private final MemberRepository memberRepository;

    @Transactional
    public void testMemberRepositoryTransactional() {
        Member m1 = memberRepository.findById(1L).orElseThrow();
        Member m2 = memberRepository.findById(1L).orElseThrow();

        System.out.println(m1 + " " + m2);
        System.out.println(m1 == m2);
    }

    @Transactional
    public MembershipPlan assignMembershipPlanToMember(
        Long memberId,
        MembershipPlan membershipPlan
    ) {
        Member member = memberRepository.findById(memberId).orElseThrow();

        member.setMembershipPlan(membershipPlan);

        // optional
        membershipPlan.setMember(member);

        return membershipPlan;
    }

    @Transactional
    public void deleteMember(Long memberId) {
        Member member = memberRepository.findById(memberId).orElseThrow();

        memberRepository.delete(member);
    }
}