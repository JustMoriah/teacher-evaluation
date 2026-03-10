// TeacherServiceImplementation: implements TeacherService with repository interaction
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import edu.utvt.hr.evaluation.teacher.entities.Teacher;
import edu.utvt.hr.evaluation.teacher.entities.repositories.TeacherRepository;

@Service
public class TeacherServiceImplementation implements TeacherService {

    // Autowired Teacher repository
    @Autowired
    private TeacherRepository teacherRepository;

    // Save teacher entity
    @Override
    public Teacher saveTeacher(Teacher teacher) {
        return this.teacherRepository.save(teacher);
    }

    // Update teacher fields by id
    @Override
    public Teacher updateTeacher(Teacher teacher, Long id) {
        Optional<Teacher> teacherOptional = this.teacherRepository.findById(id);
        if (teacherOptional.isPresent()) {
            Teacher newTeacher = teacherOptional.get();
            newTeacher.setName(teacher.getName());
            newTeacher.setTenured(teacher.getTenured());
            newTeacher.setSubjects(teacher.getSubjects());
            newTeacher.setEvaluations(teacher.getEvaluations());
            newTeacher.setClassrooms(teacher.getClassrooms());
            this.teacherRepository.save(newTeacher);
        }
        return teacherOptional.orElseThrow();
    }

    // Get teacher by id
    @Override
    public Optional<Teacher> getTeacherById(Long id) {
        return this.teacherRepository.findById(id);
    }

    // Get all teachers
    @Override
    public List<Teacher> getAllTeachers() {
        return this.teacherRepository.findAll();
    }

    // Delete teacher by id
    @Override
    public void deleteTeacherById(Long id) {
        Teacher teacher = this.teacherRepository.findById(id).orElseThrow();
        this.teacherRepository.delete(teacher);
    }

    // Get paginated teachers sorted by name
    @Override
    public Page<Teacher> getAllTeachers(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "name"));
        return this.teacherRepository.findAll(pageRequest);
    }
}