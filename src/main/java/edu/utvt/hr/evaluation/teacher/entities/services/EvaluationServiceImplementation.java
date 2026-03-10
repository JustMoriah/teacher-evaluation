// EvaluationServiceImplementation: implements EvaluationService with score calculation
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import edu.utvt.hr.evaluation.teacher.entities.Evaluation;
import edu.utvt.hr.evaluation.teacher.entities.repositories.EvaluationRepository;

@Service
public class EvaluationServiceImplementation implements EvaluationService {

    @Autowired
    private EvaluationRepository evaluationRepository;

    // Save evaluation with calculated score
    @Override
    public Evaluation saveEvaluation(Evaluation evaluation) {
        evaluation.calculateScore();
        return this.evaluationRepository.save(evaluation);
    }

    // Update evaluation, recalculate score
    @Override
    public Evaluation updateEvaluation(Evaluation evaluation, Long id) {
        Optional<Evaluation> evaluationOptional = this.evaluationRepository.findById(id);
        if (evaluationOptional.isPresent()) {
            Evaluation existingEvaluation = evaluationOptional.get();

            existingEvaluation.setTeachingClarity(evaluation.getTeachingClarity());
            existingEvaluation.setTeacherKnowledge(evaluation.getTeacherKnowledge());
            existingEvaluation.setStudentEngagement(evaluation.getStudentEngagement());
            existingEvaluation.setComments(evaluation.getComments());
            existingEvaluation.setTeacher(evaluation.getTeacher());
            existingEvaluation.setStudent(evaluation.getStudent());

            existingEvaluation.calculateScore();
            this.evaluationRepository.save(existingEvaluation);
            return existingEvaluation;
        }
        return evaluationOptional.orElseThrow(() ->
            new RuntimeException("Evaluation not found with id: " + id));
    }

    // Get evaluation by id
    @Override
    public Optional<Evaluation> getEvaluationById(Long id) {
        return this.evaluationRepository.findById(id);
    }

    // Get all evaluations
    @Override
    public List<Evaluation> getAllEvaluations() {
        return this.evaluationRepository.findAll();
    }

    // Delete evaluation and remove references from teacher and student
    @Override
    public void deleteEvaluationById(Long id) {
        Evaluation evaluation = this.evaluationRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Evaluation not found with id: " + id));

        if (evaluation.getTeacher() != null && evaluation.getTeacher().getEvaluations() != null) {
            evaluation.getTeacher().getEvaluations().remove(evaluation);
        }

        if (evaluation.getStudent() != null && evaluation.getStudent().getEvaluations() != null) {
            evaluation.getStudent().getEvaluations().remove(evaluation);
        }

        this.evaluationRepository.delete(evaluation);
    }

    // Get paginated evaluations sorted by id
    @Override
    public Page<Evaluation> getAllEvaluations(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "id"));
        return this.evaluationRepository.findAll(pageRequest);
    }
}