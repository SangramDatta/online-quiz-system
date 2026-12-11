package onlinequizback.onlinequiz.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
@Table(name = "results")
public class Result{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "result_id")
    private Integer resultId;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @Column(name = "total_questions")
    private Integer totalQuestions;

    @Column(name = "correct_answers")
    private Integer correctAnswers;

    private Integer score;

    @Column(name = "quiz_date", insertable = false, updatable = false)
    private LocalDateTime quizDate;

    public Result() {
    }

    public Integer getResultId() {
        return resultId;
    }
    public void setResultId(Integer resultId) {
        this.resultId = resultId;
    }
    public Student getStudent() {
        return student;
    }
    public void setStudent(Student student) {
        this.student = student;
    }
    public Integer getTotalQuestions() {
        return totalQuestions;
    }
    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }
    public Integer getCorrectAnswers() {
        return correctAnswers;
    }
    public void setCorrectAnswers(Integer correctAnswers) {
        this.correctAnswers = correctAnswers;
    }
    public Integer getScore() {
        return score;
    }
    public void setScore(Integer score) {
        this.score = score;
    }
    public LocalDateTime getQuizDate() {
        return quizDate;
    }
}
