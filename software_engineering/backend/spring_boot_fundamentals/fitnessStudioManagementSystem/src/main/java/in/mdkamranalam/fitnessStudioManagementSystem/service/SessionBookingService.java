package in.mdkamranalam.fitnessStudioManagementSystem.service;

import org.springframework.stereotype.Service;

import in.mdkamranalam.fitnessStudioManagementSystem.entity.Member;
import in.mdkamranalam.fitnessStudioManagementSystem.entity.SessionBooking;
import in.mdkamranalam.fitnessStudioManagementSystem.entity.Trainer;
import in.mdkamranalam.fitnessStudioManagementSystem.repository.MemberRepository;
import in.mdkamranalam.fitnessStudioManagementSystem.repository.SessionBookingRepository;
import in.mdkamranalam.fitnessStudioManagementSystem.repository.TrainerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SessionBookingService {
    private final SessionBookingRepository sessionBookingRepository;
    private final TrainerRepository trainerRepository;
    private final MemberRepository memberRepository;

    @Transactional
    public SessionBooking createNewSessionBooking(
        Long memberId,
        Long trainerId,
        SessionBooking sessionBooking
    ) {
        Member member = memberRepository.findById(memberId).orElseThrow();
        Trainer trainer = trainerRepository.findById(trainerId).orElseThrow();

        sessionBooking.setMember(member);
        sessionBooking.setTrainer(trainer);

        return sessionBookingRepository.save(sessionBooking);
    }
}
