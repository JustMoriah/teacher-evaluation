// Repository interface for Evaluation entity
// Provides CRUD operations, pagination, and sorting
package edu.utvt.hr.evaluation.teacher.entities.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.utvt.hr.evaluation.teacher.entities.Evaluation;

public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    // Standard JpaRepository methods are available
}