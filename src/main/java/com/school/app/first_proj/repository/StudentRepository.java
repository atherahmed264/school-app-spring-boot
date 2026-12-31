package com.school.app.first_proj.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.app.first_proj.entities.Student;


public interface StudentRepository extends JpaRepository<Student,Long> {
    Student findByEmail(String email);
}
