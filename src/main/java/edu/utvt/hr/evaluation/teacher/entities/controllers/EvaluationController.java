// EvaluationController: REST controller for CRUD and pagination operations on Evaluation entities
package edu.utvt.hr.evaluation.teacher.entities.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.utvt.hr.evaluation.teacher.entities.Evaluation;
import edu.utvt.hr.evaluation.teacher.entities.services.EvaluationService;

@RestController
@RequestMapping("/evaluations")
public class EvaluationController {

    @Autowired
    private EvaluationService evaluationService;

    // Get all evaluations
    @GetMapping("/all")
    public List<Evaluation> getAllEvaluations() {
        return evaluationService.getAllEvaluations();
    }

    // Get evaluation by id
    @GetMapping("/{id}")
    public ResponseEntity<Evaluation> getEvaluationById(@PathVariable Long id) {
        return ResponseEntity.of(this.evaluationService.getEvaluationById(id));
    }

    // Delete evaluation by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvaluationById(@PathVariable Long id) {
        this.evaluationService.deleteEvaluationById(id);
        return ResponseEntity.noContent().build();
    }

    // Create a new evaluation
    @PostMapping
    public ResponseEntity<Evaluation> createEvaluation(@RequestBody Evaluation evaluation) {
        return ResponseEntity.created(null).body(this.evaluationService.saveEvaluation(evaluation));
    }

    // Update an existing evaluation
    @PutMapping("/{id}")
    public ResponseEntity<Evaluation> updateEvaluation(@RequestBody Evaluation evaluation, @PathVariable Long id) {
        return new ResponseEntity<>(this.evaluationService.updateEvaluation(evaluation, id), HttpStatus.OK);
    }

    // Get paginated evaluations
    @GetMapping("/page")
    public ResponseEntity<Page<Evaluation>> getEvaluationsByPage(
            @RequestParam(defaultValue = "0", value = "page") Integer page,
            @RequestParam(defaultValue = "5", value = "size") Integer size) {
        return ResponseEntity.ok(this.evaluationService.getAllEvaluations(page, size));
    }
}