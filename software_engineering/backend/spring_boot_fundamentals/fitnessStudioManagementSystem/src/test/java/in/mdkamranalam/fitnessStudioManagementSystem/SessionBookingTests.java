package in.mdkamranalam.fitnessStudioManagementSystem;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import in.mdkamranalam.fitnessStudioManagementSystem.entity.SessionBooking;
import in.mdkamranalam.fitnessStudioManagementSystem.service.MemberService;
import in.mdkamranalam.fitnessStudioManagementSystem.service.SessionBookingService;

@SpringBootTest
public class SessionBookingTests {
    @Autowired
    private SessionBookingService sessionBookingService;

    @Autowired
    private MemberService memberService;

    @Test
    void testCreateSessionBooking() {
        SessionBooking sessionBooking = SessionBooking
                .builder()
                .sessionTime(LocalDateTime.of(2025, 11, 1, 14, 0, 0))
                .reason("Personal Training Session - Back")
                .build();
        
        SessionBooking updatedSessionBooking = sessionBookingService.createNewSessionBooking(1L, 2L, sessionBooking);

        System.out.println(updatedSessionBooking);

        memberService.deleteMember(1L);
    }
}
