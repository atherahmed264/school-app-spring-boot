package com.school.app.first_proj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.school.app.first_proj.entities.Instructor;

public interface InstructorRepository extends JpaRepository<Instructor,Long> {

}
