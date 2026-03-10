// ClassroomServiceImplementation: implements ClassroomService with repository interaction and entity checks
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
public class ClassroomServiceImplementation implements ClassroomService {

    // Autowired repositories for Classroom, Subject, Teacher
    @Autowired
    private ClassroomRepository classroomRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private TeacherRepository teacherRepository;

    // Save a classroom, resolving referenced subjects and teachers
    @Override
    public Classroom saveClassroom(Classroom classroom) {
        if (classroom.getSubjects() != null) {
            classroom.setSubjects(new ArrayList<>(classroom.getSubjects().stream()
                .map(s -> subjectRepository.findById(s.getId())
                    .orElseThrow(() -> new RuntimeException("Subject not found with id: " + s.getId())))
                .toList()));
        }

        if (classroom.getTeachers() != null) {
            classroom.setTeachers(new ArrayList<>(classroom.getTeachers().stream()
                .map(t -> teacherRepository.findById(t.getId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + t.getId())))
                .toList()));
        }

        return this.classroomRepository.save(classroom);
    }

    // Update classroom fields and associations
    @Override
    public Classroom updateClassroom(Classroom classroom, Long id) {
        Classroom existingClassroom = classroomRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Classroom not found with id: " + id));

        existingClassroom.setName(classroom.getName());
        existingClassroom.setStudents(classroom.getStudents());

        if (classroom.getSubjects() != null) {
            List<Subject> subjects = new ArrayList<>();
            for (Subject s : classroom.getSubjects()) {
                subjects.add(subjectRepository.findById(s.getId())
                    .orElseThrow(() -> new RuntimeException("Subject not found with id: " + s.getId())));
            }
            existingClassroom.setSubjects(subjects);
        }

        if (classroom.getTeachers() != null) {
            List<Teacher> teachers = new ArrayList<>();
            for (Teacher t : classroom.getTeachers()) {
                teachers.add(teacherRepository.findById(t.getId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + t.getId())));
            }
            existingClassroom.setTeachers(teachers);
        }

        return classroomRepository.save(existingClassroom);
    }

    // Get classroom by id
    @Override
    public Optional<Classroom> getClassroomById(Long id) {
        return classroomRepository.findById(id);
    }

    // Get all classrooms
    @Override
    public List<Classroom> getAllClassrooms() {
        return classroomRepository.findAll();
    }

    // Delete classroom by id
    @Override
    public void deleteClassroomById(Long id) {
        Classroom classroom = classroomRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Classroom not found with id: " + id));
        classroomRepository.delete(classroom);
    }

    // Get paginated classrooms sorted by name
    @Override
    public Page<Classroom> getAllClassrooms(Integer page, Integer size) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.ASC, "name"));
        return classroomRepository.findAll(pageRequest);
    }
}