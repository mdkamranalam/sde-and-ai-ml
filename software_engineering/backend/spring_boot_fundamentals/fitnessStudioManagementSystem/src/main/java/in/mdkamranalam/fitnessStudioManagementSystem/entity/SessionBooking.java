package in.mdkamranalam.fitnessStudioManagementSystem.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class SessionBooking {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false)
    private LocalDateTime sessionTime;

    @Column(nullable=false)
    private String reason;

    @ManyToOne
    @JoinColumn(name="member_id", nullable=false)
    @ToString.Exclude
    @JsonIgnore
    private Member member;

    @ManyToOne
    @JoinColumn(name="trainer_id", nullable=false)
    @ToString.Exclude
    @JsonIgnore
    private Trainer trainer;
}
