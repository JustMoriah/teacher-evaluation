// TeacherController: REST controller for CRUD and pagination operations on Teacher entities
package edu.utvt.hr.evaluation.teacher.entities.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.utvt.hr.evaluation.teacher.entities.Teacher;
import edu.utvt.hr.evaluation.teacher.entities.services.TeacherService;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    // Get all teachers
    @GetMapping("/all")
    public List<Teacher> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    // Get a teacher by id
    @GetMapping("/{id}")
    public ResponseEntity<Teacher> getTeacherById(@PathVariable Long id) {
        return ResponseEntity.of(this.teacherService.getTeacherById(id));
    }

    // Delete a teacher by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTeacherById(@PathVariable Long id) {
        this.teacherService.deleteTeacherById(id);
        return ResponseEntity.noContent().build();
    }

    // Create a new teacher
    @PostMapping
    public ResponseEntity<Teacher> createTeacher(@RequestBody Teacher teacher) {
        return ResponseEntity.created(null).body(this.teacherService.saveTeacher(teacher));
    }

    // Update an existing teacher
    @PutMapping("/{id}")
    public ResponseEntity<Teacher> updateTeacher(@RequestBody Teacher teacher, @PathVariable Long id) {
        return new ResponseEntity<>(this.teacherService.updateTeacher(teacher, id), HttpStatus.OK);
    }

    // Get paginated teachers
    @GetMapping("/page")
    public ResponseEntity<Page<Teacher>> getTeachersByPage(
            @RequestParam(defaultValue = "0", value = "page") Integer page,
            @RequestParam(defaultValue = "5", value = "size") Integer size) {
        return ResponseEntity.ok(this.teacherService.getAllTeachers(page, size));
    }
}