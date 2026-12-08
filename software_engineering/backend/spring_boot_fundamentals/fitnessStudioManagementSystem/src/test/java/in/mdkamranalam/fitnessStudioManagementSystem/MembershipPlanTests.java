package in.mdkamranalam.fitnessStudioManagementSystem;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import in.mdkamranalam.fitnessStudioManagementSystem.entity.MembershipPlan;
import in.mdkamranalam.fitnessStudioManagementSystem.service.MemberService;
import in.mdkamranalam.fitnessStudioManagementSystem.service.MembershipPlanService;

@SpringBootTest
public class MembershipPlanTests {
    @Autowired
    private MemberService memberService;

    @Autowired
    private MembershipPlanService membershipPlanService;

    @Test
    void testAssignMembershipPlanToMember() {
        MembershipPlan membershipPlan = MembershipPlan
                .builder()
                .provider("FitLife Club")
                .planNumber("FLC_23G")
                .validUntil(LocalDate.of(2030, 1, 1))
                .build();

        MembershipPlan updatMembershipPlan = memberService.assignMembershipPlanToMember(1L, membershipPlan);

        System.out.println(updatMembershipPlan);

        memberService.deleteMember(1L);
    }

    @Test
    void testRemoveMembershipPlanFromMember() {
        MembershipPlan membershipPlan = MembershipPlan
                .builder()
                .provider("FitLife Club")
                .planNumber("FLC_23G")
                .validUntil(LocalDate.of(2030, 1, 1))
                .build();

        MembershipPlan updatMembershipPlan = memberService.assignMembershipPlanToMember(1L, membershipPlan);

        membershipPlanService.removeMembershipPlanOfAMember(1L);
    }
}
