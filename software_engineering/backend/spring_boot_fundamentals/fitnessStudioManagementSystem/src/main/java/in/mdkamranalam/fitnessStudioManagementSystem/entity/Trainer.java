package in.mdkamranalam.fitnessStudioManagementSystem.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Trainer {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, length=100)
    private String name;

    @Column(length=100)
    private String specialization;

    @Column(nullable=false, unique=true, length=100)
    private String email;

    @OneToMany(mappedBy="trainer")
    private Set<SessionBooking> bookings = new HashSet<>();

    @ManyToMany(mappedBy="trainers")
    private Set<Zone> zones = new HashSet<>();
}
