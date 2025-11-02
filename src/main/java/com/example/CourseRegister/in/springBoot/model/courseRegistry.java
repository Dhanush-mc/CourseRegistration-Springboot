package com.example.CourseRegister.in.springBoot.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class courseRegistry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;//no need to provide value for  this spring will  autogenerate the value (1,2,.....)
    private String name ;
    private String emailId ;
    private String courseName ;

    public courseRegistry(String name, String emailId, String courseName) {
        this.name = name;
        this.emailId = emailId;
        this.courseName = courseName;
    }
    public courseRegistry()
    {

    }
}
