// StudentServiceImplementation: implements StudentService with repository interaction
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import edu.utvt.hr.evaluation.teacher.entities.Student;
import edu.utvt.hr.evaluation.teacher.entities.repositories.StudentRepository;

@Service
public class StudentServiceImplementation implements StudentService {

    // Autowired Student repository
    @Autowired
    private StudentRepository studentRepository;

    // Save a student entity
    @Override
    public Student saveStudent(Student student) {
        return this.studentRepository.save(student);
    }

    // Update student fields by id
    @Override
    public Student updateStudent(Student student, Long id) {
        Optional<Student> studentOptional = this.studentRepository.findById(id);
        if (studentOptional.isPresent()) {
            Student newStudent = studentOptional.get();
            newStudent.setName(student.getName());
            newStudent.setClassroom(student.getClassroom());
            newStudent.setEvaluations(student.getEvaluations());
            this.studentRepository.save(newStudent);
        }
        return studentOptional.orElseThrow();
    }

    // Get student by id
    @Override
    public Optional<Student> getStudentById(Long id) {
        return this.studentRepository.findById(id);
    }

    // Get all students
    @Override
    public List<Student> getAllStudents() {
        return this.studentRepository.findAll();
    }

    // Delete a student by id
    @Override
    public void deleteStudentById(Long id) {
        Student student = this.studentRepository.findById(id).orElseThrow();
        this.studentRepository.delete(student);
    }

    // Get paginated students sorted by name
    @Override
    public Page<Student> getAllStudents(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "name"));
        return this.studentRepository.findAll(pageRequest);
    }
}