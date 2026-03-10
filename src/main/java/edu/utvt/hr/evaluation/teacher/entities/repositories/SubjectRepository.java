// Repository interface for Subject entity
// Handles CRUD operations and pagination automatically
package edu.utvt.hr.evaluation.teacher.entities.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.hr.evaluation.teacher.entities.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
    // All standard methods are inherited from JpaRepository
}