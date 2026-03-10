// StudentController: REST controller for CRUD and pagination operations on Student entities
package edu.utvt.hr.evaluation.teacher.entities.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.utvt.hr.evaluation.teacher.entities.Student;
import edu.utvt.hr.evaluation.teacher.entities.services.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Get all students
    @GetMapping("/all")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
    }

    // Get a student by id
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
        return ResponseEntity.of(this.studentService.getStudentById(id));
    }

    // Delete a student by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudentById(@PathVariable Long id) {
        this.studentService.deleteStudentById(id);
        return ResponseEntity.noContent().build();
    }

    // Create a new student
    @PostMapping
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        return ResponseEntity.created(null).body(this.studentService.saveStudent(student));
    }

    // Update an existing student
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student, @PathVariable Long id) {
        return new ResponseEntity<>(this.studentService.updateStudent(student, id), HttpStatus.OK);
    }

    // Get paginated students
    @GetMapping("/page")
    public ResponseEntity<Page<Student>> getStudentsByPage(
            @RequestParam(defaultValue = "0", value = "page") Integer page,
            @RequestParam(defaultValue = "5", value = "size") Integer size) {
        return ResponseEntity.ok(this.studentService.getAllStudents(page, size));
    }
}