package onlinequizback.onlinequiz.controller;
import onlinequizback.onlinequiz.entity.Result;
import onlinequizback.onlinequiz.service.ResultService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ResultController {
    private final ResultService resultService;

    public ResultController(ResultService resultService) {
        this.resultService = resultService;}

    @PostMapping
    public Result saveResult(@RequestBody Result result) {
        return resultService.saveResult(result);}
    @GetMapping("/student/{studentId}")
    public List<Result> getStudentResults(@PathVariable Integer studentId) {
        return resultService.getStudentResults(studentId);}
}
