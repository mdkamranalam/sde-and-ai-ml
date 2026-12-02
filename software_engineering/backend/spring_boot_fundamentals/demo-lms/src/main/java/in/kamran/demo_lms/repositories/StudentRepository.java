package in.kamran.demo_lms.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.kamran.demo_lms.entities.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity, Long> {
}
