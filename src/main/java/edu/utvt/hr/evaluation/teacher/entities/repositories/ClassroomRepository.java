// Repository interface for Classroom entity
// Extends JpaRepository to provide CRUD operations and pagination automatically
package edu.utvt.hr.evaluation.teacher.entities.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.hr.evaluation.teacher.entities.Classroom;

public interface ClassroomRepository extends JpaRepository<Classroom, Long> {
    // No additional methods needed; JpaRepository provides standard methods like:
    // save, findById, findAll, deleteById, etc.
}