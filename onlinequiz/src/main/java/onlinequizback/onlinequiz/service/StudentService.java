package onlinequizback.onlinequiz.service;
import onlinequizback.onlinequiz.entity.Student;
import onlinequizback.onlinequiz.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository studentRepository;
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    public Student registerStudent(Student student) {

        if (studentRepository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException("Email already registered!");}

        return studentRepository.save(student);
    }
    public Optional<Student> login(String email, String password) {
        Optional<Student> student = studentRepository.findByEmail(email);

        if (student.isPresent() &&
                student.get().getPassword().equals(password)) {
            return student;}

        return Optional.empty();
    }
}
