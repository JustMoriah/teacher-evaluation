// Teacher entity: represents a teacher who teaches subjects in classrooms and receives evaluations
package edu.utvt.hr.evaluation.teacher.entities;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "teachers")
// Prevent infinite JSON recursion using identity references
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Teacher {

    // Primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Teacher name
    @Column(nullable = false, length = 128)
    private String name;

    // Whether teacher is tenured
    @Column(nullable = false)
    private Boolean tenured;

    // Subjects taught by this teacher
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "teacher_subject",
        joinColumns = @JoinColumn(name = "teacher_id"),
        inverseJoinColumns = @JoinColumn(name = "subject_id")
    )
    private List<Subject> subjects;

    // Evaluations received by this teacher
    @OneToMany(mappedBy = "teacher")
    private List<Evaluation> evaluations;

    // Classrooms where this teacher teaches
    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
        name = "teacher_classroom",
        joinColumns = @JoinColumn(name = "teacher_id"),
        inverseJoinColumns = @JoinColumn(name = "classroom_id")
    )
    private List<Classroom> classrooms;
}