package com.school.app.first_proj.DTO;

import java.util.List;

public record StudentResponseDTO(Long id, String firstName, String last_name, String email, StudentDetailsDTO studentDetails, List<StudentCourses> studentCourses) {
    public record StudentDetailsDTO(String phone, String address,String hobby) {}

    public record StudentCourses(Long id, String title){}
}

