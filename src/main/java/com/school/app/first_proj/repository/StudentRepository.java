package com.school.app.first_proj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.app.first_proj.entities.Student;

public interface StudentRepository extends JpaRepository<Student,Long> {

}
