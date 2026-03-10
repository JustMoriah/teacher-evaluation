// TeacherService interface: defines CRUD and pagination operations for Teacher entities
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import edu.utvt.hr.evaluation.teacher.entities.Teacher;

public interface TeacherService {

    // Save a new teacher
    public Teacher saveTeacher(Teacher teacher);

    // Update an existing teacher by id
    public Teacher updateTeacher(Teacher teacher, Long id);

    // Get a teacher by id
    public Optional<Teacher> getTeacherById(Long id);

    // Get all teachers
    public List<Teacher> getAllTeachers();

    // Delete a teacher by id
    public void deleteTeacherById(Long id);

    // Get paginated list of teachers
    public Page<Teacher> getAllTeachers(Integer page, Integer size);
}