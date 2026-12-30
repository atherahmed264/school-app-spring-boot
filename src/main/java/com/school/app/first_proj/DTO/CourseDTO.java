package com.school.app.first_proj.DTO;

import java.util.List;


// CourseDTO.java
public record CourseDTO(
        Long courseId,
        String title,
        List<InstructorSummary> instructor,   // a single object
        List<StudentSummary> students
) {
    public record InstructorSummary(Long id, String firstName, String lastName) {}
    public record StudentSummary(Long id, String firstName, String lastName) {}
 
}