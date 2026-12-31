package com.school.app.first_proj.Controller;

import com.school.app.first_proj.repository.StudentRepository;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.school.app.first_proj.DTO.CourseDTO;
import com.school.app.first_proj.DTO.StudentResponseDTO;
import com.school.app.first_proj.DTO.StudentResponseDTO.StudentCourses;
import com.school.app.first_proj.DTO.StudentResponseDTO.StudentDetailsDTO;
import com.school.app.first_proj.DTO.CourseDTO.InstructorSummary;
import com.school.app.first_proj.DTO.CourseDTO.StudentSummary;

import com.school.app.first_proj.Services.SchoolServiceInterface;
import com.school.app.first_proj.entities.Course;
import com.school.app.first_proj.entities.Instructor;
import com.school.app.first_proj.entities.Student;
import com.school.app.first_proj.entities.StudentDetails;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("/api/v1")
public class SchoolController {

  
    SchoolServiceInterface schoolService;

    @Autowired
    public SchoolController(SchoolServiceInterface schoolService){
        this.schoolService = schoolService;
       
    }

    @GetMapping("/students")
    public List<StudentResponseDTO> getStudents(@RequestParam(required = false) Map<String,String> params) {
        List<Student> students = this.schoolService.getAllStudents();
        List<StudentResponseDTO> response = new ArrayList<>();

        for(Student stu: students){
            StudentDetails stDetails = stu.getStudentDetails();
            StudentDetailsDTO details = new StudentDetailsDTO(stDetails.getPhone(),stDetails.getAddress(),stDetails.getHobby());

            List<StudentCourses> crs = stu.getCourses().stream().map(x -> new StudentCourses(x.getCourseId(), x.getTitle())).toList();

            StudentResponseDTO res = new StudentResponseDTO(stu.getStudentId(),stu.getFirstName(), stu.getLastName(), stu.getEmail(), details, crs);

            response.add(res);
        }
        return response;
    }

    @GetMapping("/courses")
    public List<CourseDTO> getCourses(@RequestParam(required = false) Map<String,String> params) {
        List<Course> courses = this.schoolService.getAllCourses();
        List<CourseDTO> response = new ArrayList<>();
        for(Course course:courses){
            List<InstructorSummary> inst = course.getInstructors().stream().map(x -> new InstructorSummary(x.getInstructorId(), x.getFirstName(), x.getLastName())).toList();
            List<StudentSummary> stu = course.getStudents().stream().map(x -> new StudentSummary(x.getStudentId(), x.getFirstName(), x.getLastName())).toList();
            CourseDTO c = new CourseDTO(course.getCourseId(),course.getTitle(),inst,stu);
            response.add(c);
        }   
        return response;
    }

    @GetMapping("/instructors")
    public List<Instructor> getInstructors(@RequestParam(required = false) Map<String,String> params) {
        return this.schoolService.getAllInstructors();
    }

    @PostMapping("/students")
    public Student addStudents(@RequestBody Student body) {
        
        return this.schoolService.savStudent(body);
    }


    
}
