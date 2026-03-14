package org.example.vaibhavFirstSpring.service;

import org.example.vaibhavFirstSpring.entity.Student;
import org.example.vaibhavFirstSpring.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Save student
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get student by id
    public Student getStudentById(Long id) {
        Optional<Student> student = studentRepository.findById(id);
        return student.orElse(null);
    }

    // Update student
    public Student updateStudent(Long id, Student newStudent) {
        Student student = studentRepository.findById(id).orElse(null);

        if (student != null) {
            student.setName(newStudent.getName());
            student.setCourse(newStudent.getCourse());
            return studentRepository.save(student);
        }

        return null;
    }

    // Delete student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}