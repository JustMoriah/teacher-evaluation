// Repository interface for Student entity
// Provides standard CRUD and pagination methods
package edu.utvt.hr.evaluation.teacher.entities.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.hr.evaluation.teacher.entities.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository provides: save, findById, findAll, delete, etc.
}