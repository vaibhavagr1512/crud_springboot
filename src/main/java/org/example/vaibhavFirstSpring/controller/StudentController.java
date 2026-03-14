package org.example.vaibhavFirstSpring.controller;

import org.example.vaibhavFirstSpring.entity.Student;
import org.example.vaibhavFirstSpring.repository.StudentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

    @RestController
    @RequestMapping("/students")
    public class StudentController {

        private final StudentRepository repository;

        public StudentController(StudentRepository repository) {
            this.repository = repository;
        }

        @GetMapping
        public List<Student> getAllStudents() {
            return repository.findAll();
        }

        @PostMapping
        public Student addStudent(@RequestBody Student student) {
            return repository.save(student);
        }

        @DeleteMapping("/{id}")
        public void deleteStudent(@PathVariable Long id) {
            repository.deleteById(id);
        }
    }

