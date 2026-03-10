// ClassroomService interface: defines CRUD and pagination operations for Classroom entities
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import edu.utvt.hr.evaluation.teacher.entities.Classroom;

public interface ClassroomService {

    // Save a new classroom
    public Classroom saveClassroom(Classroom classroom);

    // Update an existing classroom by id
    public Classroom updateClassroom(Classroom classroom, Long id);

    // Get a classroom by id
    public Optional<Classroom> getClassroomById(Long id);

    // Get all classrooms
    public List<Classroom> getAllClassrooms();

    // Delete a classroom by id
    public void deleteClassroomById(Long id);

    // Get paginated list of classrooms
    public Page<Classroom> getAllClassrooms(Integer page, Integer size);
}