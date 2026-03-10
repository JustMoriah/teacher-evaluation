// Repository interface for Teacher entity
// Provides CRUD, pagination, and sorting functionality
package edu.utvt.hr.evaluation.teacher.entities.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.hr.evaluation.teacher.entities.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    // No extra methods required; JpaRepository covers standard operations
}