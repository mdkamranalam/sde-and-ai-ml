package in.mdkamranalam.fitnessStudioManagementSystem;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import in.mdkamranalam.fitnessStudioManagementSystem.dto.CMemberInfo;
import in.mdkamranalam.fitnessStudioManagementSystem.dto.IMemberInfo;
import in.mdkamranalam.fitnessStudioManagementSystem.dto.MembershipTierStats;
import in.mdkamranalam.fitnessStudioManagementSystem.entity.Member;
import in.mdkamranalam.fitnessStudioManagementSystem.repository.MemberRepository;
import in.mdkamranalam.fitnessStudioManagementSystem.service.MemberService;
import jakarta.transaction.Transactional;

@SpringBootTest
class FitnessStudioManagementSystemApplicationTests {
	@Autowired
	private MemberRepository memberRepository;

	@Autowired
	private MemberService memberService;

	@Test
	@Transactional
	void testMember() {
		List<Member> memberList = memberRepository.findAll();

		for (var member : memberList) {
			System.out.println(member.getBookings());
		}
	}

	@Test
	void testMemberOptimized() {
		List<Member> memberList = memberRepository.getAllMemberWithSessionBookings();

		for (var member : memberList) {
			System.out.println(member);
		}
	}

	@Test
	void testMemberProjecttionInterface() {
		List<IMemberInfo> memberList = memberRepository.getAllMembers();

		for (var member : memberList) {
			System.out.print(member.getId() + " ");
			System.out.print(member.getName() + " ");
			System.out.print(member.getEmail() + "\n");
		}
	}
	
	@Test
	void testMemberProjecttionConcrete() {
		List<CMemberInfo> memberList = memberRepository.getAllMemberConcrete();

		for (var member : memberList) {
			System.out.print(member.getId() + " ");
			System.out.print(member.getName() + "\n");
		}
	}

	@Test
	void testMemberAggregation() {
		List<MembershipTierStats> memberList = memberRepository.getMembershipTierStats();

		for (var member : memberList) {
			System.out.print(member.getMembershipTier() + " ");
			System.out.print(member.getCount() + "\n");
		}
	}

	@Test
	void testMemberUpdate() {
		int noOfEffectedRows = memberRepository.updateMemberById(51L, "Priya Patel Sharma");
		System.out.println(noOfEffectedRows);
	}

	@Test
	void testMemberService() {
		memberService.testMemberRepositoryTransactional();
	}

}
