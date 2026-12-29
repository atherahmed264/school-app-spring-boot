package com.school.app.first_proj.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "student_detail")
public class StudentDetails {

    public StudentDetails(){ }

    public StudentDetails(String phone, String address, String hobby){
        this.phone = phone;
        this.address = address;
        this.hobby = hobby;
    }
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long studentDetailId;

    @Column(name = "phone")
    private String phone;

    @Column(name = "address")
    private String address;

    @Column(name = "hobby")
    private String hobby;

    public Long getStudentDetailId() {
        return studentDetailId;
    }

    public String getHobby() {
        return hobby;
    }

    public String getPhone() {
        return phone;
    }

    public String getAddress() {
        return address;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}

