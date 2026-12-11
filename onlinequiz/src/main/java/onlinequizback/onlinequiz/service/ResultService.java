package onlinequizback.onlinequiz.service;
import onlinequizback.onlinequiz.entity.Result;
import onlinequizback.onlinequiz.repository.ResultRepository;
import onlinequizback.onlinequiz.entity.Student;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ResultService {
    private final ResultRepository resultRepository;
    public ResultService(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }
    public Result saveResult(Result result) {
        return resultRepository.save(result);
    }
    public List<Result> getStudentResults(Integer studentId) {
        return resultRepository.findByStudentStudentId(studentId);
    }
}
