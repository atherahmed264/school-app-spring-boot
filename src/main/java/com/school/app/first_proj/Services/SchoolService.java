package com.school.app.first_proj.Services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.school.app.first_proj.entities.Course;
import com.school.app.first_proj.entities.Instructor;
import com.school.app.first_proj.entities.Student;
import com.school.app.first_proj.repository.CourseRepository;
import com.school.app.first_proj.repository.InstructorRepository;
import com.school.app.first_proj.repository.StudentRepository;

@Service
public class SchoolService implements SchoolServiceInterface{

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    @Autowired
    public SchoolService(StudentRepository studentRepository,CourseRepository courseRepository, InstructorRepository instructorRepository){
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    

    @Override
    public List<Student> getAllStudents() {
        List<Student> students = this.studentRepository.findAll();
        return students;
    }

    @Override
    public List<Course> getAllCourses() {
        List<Course> courses = this.courseRepository.findAll();
        return courses;
    }

    @Override
    public List<Instructor> getAllInstructors() {
        List<Instructor> instructors = this.instructorRepository.findAll();
        return instructors;
    }
}

