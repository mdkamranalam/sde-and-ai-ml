package in.kamran.demo_lms.services;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

import org.modelmapper.ModelMapper;
import org.springframework.util.ReflectionUtils;
import org.springframework.stereotype.Service;

import in.kamran.demo_lms.dtos.StudentDTO;
import in.kamran.demo_lms.entities.StudentEntity;
import in.kamran.demo_lms.exceptions.ResourceNotFoundException;
import in.kamran.demo_lms.repositories.StudentRepository;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public StudentService(
            StudentRepository studentRepository,
            ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    // Get Student By ID
    public StudentDTO getStudentById(Long studentId) {
        StudentEntity studentEntity = studentRepository.findById(studentId).orElse(null);
        return modelMapper.map(studentEntity, StudentDTO.class);
    }

    // Get All Students
    public List<StudentDTO> getAllStudents() {
        return studentRepository
                .findAll()
                .stream()
                .map(studentEntity -> modelMapper.map(studentEntity, StudentDTO.class))
                .toList();
    }

    // Create Student
    public StudentDTO createStudent(StudentDTO student) {
        StudentEntity studentEntity = modelMapper.map(student, StudentEntity.class);

        studentRepository.save(studentEntity);
        return modelMapper.map(studentEntity, StudentDTO.class);
    }

    // Update Student By ID
    public StudentDTO updateStudentById(Long studentId, StudentDTO student) {
        isExistsByStudentId(studentId);

        StudentEntity studentEntity = modelMapper.map(student, StudentEntity.class);
        studentEntity.setId(studentId);

        StudentEntity updatedStudent = studentRepository.save(studentEntity);
        return modelMapper.map(updatedStudent, StudentDTO.class);
    }

    // Partial Update Student By ID
    public StudentDTO partialUpdateStudentById(Long studentId, Map<String, Object> studentUpdates) {
        isExistsByStudentId(studentId);

        StudentEntity studentEntity = studentRepository.findById(studentId).get();
        studentUpdates.forEach((field, value) -> {
            Field fieldToUpdate = ReflectionUtils.findField(StudentEntity.class, field);

            if (fieldToUpdate == null) {
                return;
            }

            fieldToUpdate.setAccessible(true);
            ReflectionUtils.setField(fieldToUpdate, studentEntity, value);
        });

        studentRepository.save(studentEntity);
        return modelMapper.map(studentEntity, StudentDTO.class);
    }

    // Delete Student By ID
    public boolean deleteStudentById(Long studentId) {
        isExistsByStudentId(studentId);

        studentRepository.deleteById(studentId);
        return true;
    }

    // Check Existing Student By ID
    private void isExistsByStudentId(Long studentId) {
        boolean existsById = isExistsById(studentId);

        if (!existsById) {
            throw new ResourceNotFoundException("Student with ID " + studentId + " is not found");
        }
    }

    private boolean isExistsById(Long studentId) {
        return studentRepository.existsById(studentId);
    }
}
