// StudentService interface: defines CRUD and pagination operations for Student entities
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import edu.utvt.hr.evaluation.teacher.entities.Student;

public interface StudentService {

    // Save a new student
    public Student saveStudent(Student student);

    // Update an existing student by id
    public Student updateStudent(Student student, Long id);

    // Get a student by id
    public Optional<Student> getStudentById(Long id);

    // Get all students
    public List<Student> getAllStudents();

    // Delete a student by id
    public void deleteStudentById(Long id);

    // Get paginated list of students
    public Page<Student> getAllStudents(Integer page, Integer size);
}