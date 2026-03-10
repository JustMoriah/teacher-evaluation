// EvaluationService interface: defines CRUD and pagination operations for Evaluation entities
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import edu.utvt.hr.evaluation.teacher.entities.Evaluation;

public interface EvaluationService {

    // Save a new evaluation
    public Evaluation saveEvaluation(Evaluation evaluation);

    // Update an existing evaluation by id
    public Evaluation updateEvaluation(Evaluation evaluation, Long id);

    // Get an evaluation by id
    public Optional<Evaluation> getEvaluationById(Long id);

    // Get all evaluations
    public List<Evaluation> getAllEvaluations();

    // Delete an evaluation by id
    public void deleteEvaluationById(Long id);

    // Get paginated evaluations
    public Page<Evaluation> getAllEvaluations(Integer page, Integer size);
}