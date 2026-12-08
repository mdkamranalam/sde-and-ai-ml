package in.mdkamranalam.fitnessStudioManagementSystem.entity;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Zone {
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private Long id;

    @Column(nullable=false, unique=true, length=100)
    private String name;

    @OneToOne
    @JoinColumn(name="head_trainer_id", nullable=false)
    private Trainer headTrainer;

    @ManyToMany
    @JoinTable(name="trainer_zone", 
        joinColumns={
            @JoinColumn(name="zone_id")
        },
        inverseJoinColumns={
            @JoinColumn(name="trainer_id")
        }
    )
    private Set<Trainer> trainers = new HashSet<>();
}
