// SubjectService interface: defines CRUD and pagination operations for Subject entities
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import edu.utvt.hr.evaluation.teacher.entities.Subject;

public interface SubjectService {

    // Save a new subject
    public Subject saveSubject(Subject subject);

    // Update an existing subject by id
    public Subject updateSubject(Subject subject, Long id);

    // Get a subject by id
    public Optional<Subject> getSubjectById(Long id);

    // Get all subjects
    public List<Subject> getAllSubjects();

    // Delete a subject by id
    public void deleteSubjectById(Long id);

    // Get paginated list of subjects
    public Page<Subject> getAllSubjects(Integer page, Integer size);
}