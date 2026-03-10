// SubjectServiceImplementation: implements SubjectService with repository interaction and entity resolution
package edu.utvt.hr.evaluation.teacher.entities.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import edu.utvt.hr.evaluation.teacher.entities.Classroom;
import edu.utvt.hr.evaluation.teacher.entities.Subject;
import edu.utvt.hr.evaluation.teacher.entities.Teacher;
import edu.utvt.hr.evaluation.teacher.entities.repositories.ClassroomRepository;
import edu.utvt.hr.evaluation.teacher.entities.repositories.SubjectRepository;
import edu.utvt.hr.evaluation.teacher.entities.repositories.TeacherRepository;

@Service
public class SubjectServiceImplementation implements SubjectService {

    // Autowired repositories
    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    @Autowired
    private ClassroomRepository classroomRepository;

    // Save a subject with fetched teacher and classroom entities
    @Override
    public Subject saveSubject(Subject subject) {
        if (subject.getTeachers() != null) {
            subject.setTeachers(new ArrayList<>(subject.getTeachers().stream()
                .map(t -> teacherRepository.findById(t.getId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + t.getId())))
                .toList()));
        }

        if (subject.getClassrooms() != null) {
            subject.setClassrooms(new ArrayList<>(subject.getClassrooms().stream()
                .map(c -> classroomRepository.findById(c.getId())
                    .orElseThrow(() -> new RuntimeException("Classroom not found with id: " + c.getId())))
                .toList()));
        }

        return subjectRepository.save(subject);
    }

    // Update subject fields and associations
    @Override
    public Subject updateSubject(Subject subject, Long id) {
        Subject existingSubject = subjectRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Subject not found with id: " + id));

        existingSubject.setName(subject.getName());

        if (subject.getTeachers() != null) {
            List<Teacher> teachers = new ArrayList<>();
            for (Teacher t : subject.getTeachers()) {
                teachers.add(teacherRepository.findById(t.getId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + t.getId())));
            }
            existingSubject.setTeachers(teachers);
        }

        if (subject.getClassrooms() != null) {
            List<Classroom> classrooms = new ArrayList<>();
            for (Classroom c : subject.getClassrooms()) {
                classrooms.add(classroomRepository.findById(c.getId())
                    .orElseThrow(() -> new RuntimeException("Classroom not found with id: " + c.getId())));
            }
            existingSubject.setClassrooms(classrooms);
        }

        return subjectRepository.save(existingSubject);
    }

    // Get subject by id
    @Override
    public Optional<Subject> getSubjectById(Long id) {
        return subjectRepository.findById(id);
    }

    // Get all subjects
    @Override
    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    // Delete subject by id
    @Override
    public void deleteSubjectById(Long id) {
        Subject subject = subjectRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Subject not found with id: " + id));
        subjectRepository.delete(subject);
    }

    // Get paginated subjects sorted by name
    @Override
    public Page<Subject> getAllSubjects(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "name"));
        return subjectRepository.findAll(pageRequest);
    }
}