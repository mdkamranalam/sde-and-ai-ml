package in.kamran.demo_lms.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.kamran.demo_lms.dtos.StudentDTO;
import in.kamran.demo_lms.exceptions.ResourceNotFoundException;
import in.kamran.demo_lms.services.StudentService;
import jakarta.validation.Valid;

@RestController
@RequestMapping(path="/students")
public class StudentController {

    private final StudentService studentService;

    StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/{studentId}")
    public StudentDTO getStudentById(
            @PathVariable Long studentId
    ) {
        throw new ResourceNotFoundException("Student details not found");
    }

    @GetMapping
    public List<StudentDTO> getStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    public StudentDTO createStudent(
            @RequestBody @Valid StudentDTO student
    ) {
        return studentService.createStudent(student);
    }

    @PutMapping("/{studentId}")
    public StudentDTO updateStudentById(
        @PathVariable Long studentId,
        @RequestBody @Valid StudentDTO student
    ) {
        return studentService.updateStudentById(studentId, student);
    }

    @PatchMapping("/{studentId}")
    public StudentDTO partialUpdateStudentById(
            @PathVariable Long studentId,
            @RequestBody Map<String, Object> studentUpdates
    ) {
        return studentService.partialUpdateStudentById(studentId, studentUpdates);
    }

    @DeleteMapping("/{studentId}")
    public boolean deleteStudentById(
            @PathVariable Long studentId
    ) {
        return studentService.deleteStudentById(studentId);
    }
}
