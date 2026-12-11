package onlinequizback.onlinequiz.repository;
import onlinequizback.onlinequiz.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Integer> {
    List<Result> findByStudentStudentId(Integer studentId);}
