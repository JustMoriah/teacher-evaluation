// Classroom entity: represents a classroom with students, subjects, and teachers
package edu.utvt.hr.evaluation.teacher.entities;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name = "classrooms")
// Prevent infinite JSON recursion using identity references
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Classroom {

    // Primary key for the classroom
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Classroom name
    @Column(nullable = false, length = 32)
    private String name;

    // One-to-many relationship with students
    @OneToMany(mappedBy = "classroom")
    private List<Student> students;

    // Many-to-many relationship with subjects taught in this classroom
    @ManyToMany(mappedBy = "classrooms", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Subject> subjects;

    // Many-to-many relationship with teachers teaching in this classroom
    @ManyToMany(mappedBy = "classrooms", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Teacher> teachers;
}