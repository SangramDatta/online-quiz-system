package onlinequizback.onlinequiz.controller;

import onlinequizback.onlinequiz.entity.Student;
import onlinequizback.onlinequiz.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {
    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    // Registy
    @PostMapping("/register")
    public Student register(@RequestBody Student student) {
        return studentService.registerStudent(student);
    }
    // Login
    @PostMapping("/login")
    public Optional<Student> login(@RequestBody Student student) {
        return studentService.login(
                student.getEmail(),
                student.getPassword()
        );
    }
}
