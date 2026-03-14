package org.example.vaibhavFirstSpring.repository;

import org.example.vaibhavFirstSpring.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

}