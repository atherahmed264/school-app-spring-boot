package com.school.app.first_proj.Services;

import java.util.List;

import com.school.app.first_proj.entities.Course;
import com.school.app.first_proj.entities.Instructor;
import com.school.app.first_proj.entities.Student;

public interface SchoolServiceInterface {
    public List<Student> getAllStudents();
    public List<Course> getAllCourses();
    public List<Instructor> getAllInstructors();

    public Student savStudent(Student student);
}
