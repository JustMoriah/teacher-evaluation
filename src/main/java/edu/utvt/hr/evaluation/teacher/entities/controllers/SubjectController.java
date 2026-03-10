// SubjectController: REST controller for CRUD and pagination operations on Subject entities
package edu.utvt.hr.evaluation.teacher.entities.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.utvt.hr.evaluation.teacher.entities.Subject;
import edu.utvt.hr.evaluation.teacher.entities.services.SubjectService;

@RestController
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService subjectService;

    // Get all subjects
    @GetMapping("/all")
    public List<Subject> getAllSubjects() {
        return subjectService.getAllSubjects();
    }

    // Get a subject by id
    @GetMapping("/{id}")
    public ResponseEntity<Subject> getSubjectById(@PathVariable Long id) {
        return ResponseEntity.of(this.subjectService.getSubjectById(id));
    }

    // Delete a subject by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSubjectById(@PathVariable Long id) {
        this.subjectService.deleteSubjectById(id);
        return ResponseEntity.noContent().build();
    }

    // Create a new subject
    @PostMapping
    public ResponseEntity<Subject> createSubject(@RequestBody Subject subject) {
        return ResponseEntity.created(null).body(this.subjectService.saveSubject(subject));
    }

    // Update an existing subject
    @PutMapping("/{id}")
    public ResponseEntity<Subject> updateSubject(@RequestBody Subject subject, @PathVariable Long id) {
        return new ResponseEntity<>(this.subjectService.updateSubject(subject, id), HttpStatus.OK);
    }

    // Get paginated subjects
    @GetMapping("/page")
    public ResponseEntity<Page<Subject>> getSubjectsByPage(
            @RequestParam(defaultValue = "0", value = "page") Integer page,
            @RequestParam(defaultValue = "5", value = "size") Integer size) {
        return ResponseEntity.ok(this.subjectService.getAllSubjects(page, size));
    }
}