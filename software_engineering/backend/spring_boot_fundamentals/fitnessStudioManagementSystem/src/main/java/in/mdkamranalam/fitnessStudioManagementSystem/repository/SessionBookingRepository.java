package in.mdkamranalam.fitnessStudioManagementSystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.mdkamranalam.fitnessStudioManagementSystem.entity.SessionBooking;

public interface SessionBookingRepository extends JpaRepository<SessionBooking, Long> {

}
