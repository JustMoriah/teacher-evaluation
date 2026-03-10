// Evaluation entity: represents a teacher evaluation submitted by a student
package edu.utvt.hr.evaluation.teacher.entities;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import edu.utvt.hr.evaluation.teacher.common.Q1Answers;
import edu.utvt.hr.evaluation.teacher.common.Q2Answers;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "evaluations")
// Prevent infinite JSON recursion using identity references
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Evaluation {

    // Primary key for evaluation
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Answer to question about teaching clarity
    @Enumerated(EnumType.STRING)
    private Q1Answers teachingClarity;

    // Answer to question about teacher knowledge
    @Enumerated(EnumType.STRING)
    private Q1Answers teacherKnowledge;

    // Answer to question about student engagement
    @Enumerated(EnumType.STRING)
    private Q2Answers studentEngagement;

    // Optional student comments
    @Column(length = 1024)
    private String comments;

    // Computed score based on the three answers
    @Column(nullable = false)
    private Float score;

    // Many-to-one relationship to teacher being evaluated
    @ManyToOne
    @JoinColumn(name = "teacher_id")
    private Teacher teacher;

    // Many-to-one relationship to student submitting evaluation
    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    //Calculates the score based on teachingClarity, teacherKnowledge, and studentEngagement.
    //Q1Answers are converted ordinally (0-10), Q2Answers mapped to 0-10 scale.
    public void calculateScore() {
        int tc = teachingClarity != null ? teachingClarity.ordinal() : 0;
        int tk = teacherKnowledge != null ? teacherKnowledge.ordinal() : 0;

        int se;
        if (studentEngagement != null) {
            switch(studentEngagement) {
                case NEVER -> se = 0;
                case RARELY -> se = 2;
                case SOMETIMES -> se = 5;
                case OFTEN -> se = 8;
                case ALWAYS -> se = 10;
                default -> se = 0;
            }
        } else {
            se = 0;
        }

        // Average the three values for final score
        this.score = (tc + tk + se) / 3.0f;
    }
}