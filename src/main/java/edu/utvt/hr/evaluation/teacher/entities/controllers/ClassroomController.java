// ClassroomController: REST controller for CRUD and pagination operations on Classroom entities
package edu.utvt.hr.evaluation.teacher.entities.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import edu.utvt.hr.evaluation.teacher.entities.Classroom;
import edu.utvt.hr.evaluation.teacher.entities.services.ClassroomService;

@RestController
@RequestMapping("/classrooms")
public class ClassroomController {

    @Autowired
    private ClassroomService classroomService;

    // Get all classrooms
    @GetMapping("/all")
    public List<Classroom> getAllClassrooms() {
        return classroomService.getAllClassrooms();
    }

    // Get a classroom by id
    @GetMapping("/{id}")
    public ResponseEntity<Classroom> getClassroomById(@PathVariable Long id) {
        return ResponseEntity.of(this.classroomService.getClassroomById(id));
    }

    // Delete a classroom by id
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClassroomById(@PathVariable Long id) {
        this.classroomService.deleteClassroomById(id);
        return ResponseEntity.noContent().build();
    }

    // Create a new classroom
    @PostMapping
    public ResponseEntity<Classroom> createClassroom(@RequestBody Classroom classroom) {
        return ResponseEntity.created(null).body(this.classroomService.saveClassroom(classroom));
    }

    // Update an existing classroom
    @PutMapping("/{id}")
    public ResponseEntity<Classroom> updateClassroom(@RequestBody Classroom classroom, @PathVariable Long id) {
        return new ResponseEntity<>(this.classroomService.updateClassroom(classroom, id), HttpStatus.OK);
    }

    // Get paginated classrooms
    @GetMapping("/page")
    public ResponseEntity<Page<Classroom>> getClassroomsByPage(
            @RequestParam(defaultValue = "0", value = "page") Integer page,
            @RequestParam(defaultValue = "5", value = "size") Integer size) {
        return ResponseEntity.ok(this.classroomService.getAllClassrooms(page, size));
    }
}